package com.fecamp19.backend.services.interactions;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.fecamp19.backend.enums.ROLE;
import com.fecamp19.backend.models.iam.UserRole;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import com.fecamp19.backend.dtos.interactions.request.CreateConversationRequestDTO;
import com.fecamp19.backend.dtos.interactions.request.GetAllBoard_ConversationQueryDTO;
import com.fecamp19.backend.dtos.interactions.request.UpdateConversationRequestDTO;
import com.fecamp19.backend.dtos.interactions.response.CU_ConversationResponseDTO;
import com.fecamp19.backend.dtos.interactions.response.GetAllConversationResponseDTO;
import com.fecamp19.backend.dtos.interactions.utils.ConversationResponseDTO;
import com.fecamp19.backend.dtos.interactions.utils.MetaDTO;
import com.fecamp19.backend.models.classroom.Material;
import com.fecamp19.backend.models.iam.User;
import com.fecamp19.backend.models.interaction.Board;
import com.fecamp19.backend.models.interaction.Conversation;
import com.fecamp19.backend.repositories.classroom.MaterialRepository;
import com.fecamp19.backend.repositories.iam.UserRepository;
import com.fecamp19.backend.repositories.interaction.BoardRepository;
import com.fecamp19.backend.repositories.interaction.ConversationRepository;
import com.fecamp19.backend.services.storage.S3StorageService;
import com.fecamp19.backend.services.storage.S3UploadResponse;
import com.fecamp19.backend.services.webapi.ApiService;

import jakarta.transaction.Transactional;

@Service
public class ConversationService {
    @Autowired
    private ConversationRepository conversationRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private BoardRepository boardRepository;

    @Autowired
    private ApiService apiService;

    @Autowired
    private S3StorageService s3StorageService;
    
    @Autowired
    private MaterialRepository materialRepository;

    private ConversationResponseDTO convertConversationToDTO(Conversation conversation, Long userId) {
        User user = userRepository.findById(conversation.getUser().getId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"User not found"));
        String displayName;
        if (user.getCamper() != null) {
            displayName = user.getCamper().getName();
        } else {
            displayName = user.getStaff().getName();
        }
        List<ROLE> roles = new ArrayList<>();
        user.getRoles().forEach(ur -> roles.add(ur.getRole().getRoleName()));
        return new ConversationResponseDTO(
                conversation.getId(),
                conversation.getMessage(),
                new ConversationResponseDTO.AuthorDTO(
                        displayName,
                        roles,
                        user.getProfileType()
                ),
                user.getId().equals(userId), // required by frontend
                conversation.getCreatedAt().toString(),
                conversation.getUpdatedAt().toString(),
                conversation.getMaterials() == null ? List.of() : conversation.getMaterials().stream().map(Material::getFileUrl).toList()
        );
    }

    private Page<Conversation> getAllConversations(Integer page, Integer size, Long board_id, String order) {
        Pageable pageable;
        Sort.Direction direction;
        if(order == null || order.equalsIgnoreCase("asc")) {
            direction = Sort.Direction.ASC;
        } else {
            direction = Sort.Direction.DESC;
        }
        if(page == null || size == null) {
            pageable = Pageable.unpaged(Sort.by(direction, "createdAt"));
        } else {
            pageable = PageRequest.of(page,size, direction, "createdAt"); // frontend wants it to be in ascending order.
        }
        return conversationRepository.findByBoardId(board_id, pageable);
    }

    @Transactional
    public GetAllConversationResponseDTO getAllConversation(Long userId, Long boardId, GetAllBoard_ConversationQueryDTO dto) {
        try {
            Page<Conversation> conversationPage;
            if(dto.page() == null || dto.limit() == null) {
                conversationPage = getAllConversations(null, null, boardId, dto.order());
            } else {
                conversationPage = getAllConversations(dto.page() - 1, dto.limit(), boardId, dto.order());
            }

            MetaDTO meta = new MetaDTO(
                    (int) conversationPage.getTotalElements(), // totalItems
                    conversationPage.getSize(),                // limit (k)
                    conversationPage.getTotalPages(),          // totalPages
                    conversationPage.getNumber() + 1           // currentPage
            );
            List<ConversationResponseDTO> data = conversationPage.getContent().stream()
                    .map(conversation -> convertConversationToDTO(conversation, userId))
                    .toList();
            return new GetAllConversationResponseDTO("success", data, meta);
        } catch (Exception e) {
            throw new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR, "An error occurred while fetching conversations : " + e.getMessage()
            );
        }
    }

    public CU_ConversationResponseDTO createConversation(Long boardId,Long userId, CreateConversationRequestDTO body, List<MultipartFile> files) {
        Board board = boardRepository.findById(boardId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"Board not found"));
        User user =  userRepository.findById(userId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"User not found"));
        Conversation conversation = conversationRepository.save(Conversation.builder()
                .message((body == null || body.message() == null) ? "" : body.message())
                .user(user)
                .materials(null)
                .board(board)
                .build());

        List<Material> materials = files == null || files.isEmpty() ? List.of() : 
                    (
                        files.stream().map(
                        multipartFile -> {
                            try {
                                S3UploadResponse response = s3StorageService.uploadFile(multipartFile);
                                
                                Material material = Material.builder()
                                .title(board.getTopic())
                                .description(board.getDescription())
                                .fileName(multipartFile.getOriginalFilename())
                                .fileType(multipartFile.getContentType())
                                .fileSize((int) multipartFile.getSize())
                                .fileUrl(response.fileUrl())
                                .fileKey(response.fileKey())
                                .conversation(conversation)
                                .board(board)
                                .build();

                                materialRepository.save(material);
                                return material;
                            } catch (Exception e) {
                                throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Failed to upload file");
                            }
                        }
                    ).toList());

        conversation.setMaterials(materials);
        board.setUpdatedAt(conversation.getCreatedAt());
        boardRepository.save(board); // update board updatedAt
        apiService.postLineNotify(board, userId).subscribe();

        return new CU_ConversationResponseDTO("success",convertConversationToDTO(conversation, userId));
    }

    public CU_ConversationResponseDTO updateConversation(Long conversationId,Long userId, UpdateConversationRequestDTO body, List<MultipartFile> files) {
        if(body == null && files == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Please provide at least one field (message or files) to update");
        }
        Conversation conversation = conversationRepository.findById(conversationId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"Conversation not found"));
        Board board = conversation.getBoard();
        if (!conversation.getUser().getId().equals(userId)) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED,"Conversation isn't owned by this user");
        }
        if (body != null && body.message() != null) {
            conversation.setMessage(body.message());
        }

        Conversation updatedConversation = conversationRepository.save(conversation);
        
        if(files != null || (body != null && body.emptyUrl())) {
            conversation.getMaterials().forEach(material -> {
               try {
                   s3StorageService.deleteFile(material.getFileKey());
                   materialRepository.delete(material);
                } catch (Exception e) {
                    throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Failed to delete file");
                } 
            });

            List<Material> materials = (body != null && body.emptyUrl()) ? List.of() : 
                (
                    files.stream().map(
                    multipartFile -> {
                        try {
                            S3UploadResponse response = s3StorageService.uploadFile(multipartFile);
                            
                            Material material = Material.builder()
                            .title(board.getTopic())
                            .description(board.getDescription())
                            .fileName(multipartFile.getOriginalFilename())
                            .fileType(multipartFile.getContentType())
                            .fileSize((int) multipartFile.getSize())
                            .fileUrl(response.fileUrl())
                            .fileKey(response.fileKey())
                            .conversation(conversation)
                            .board(board)
                            .build();
                            
                            materialRepository.save(material);
                            return material;
                        } catch (Exception e) {
                            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Failed to upload file" + files.isEmpty());
                        }
                    }
                ).toList());
                updatedConversation.setMaterials(materials);
            }

            board.setUpdatedAt(updatedConversation.getUpdatedAt());
            boardRepository.save(board); // update board updatedAt
            
            return new CU_ConversationResponseDTO("success",convertConversationToDTO(updatedConversation, userId));
        }
        
        public void deleteConversation(Long conversationId, Long userId) {
            Conversation conversation = conversationRepository.findById(conversationId)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"Conversation not found"));
            Board board = conversation.getBoard();
        if (conversation.getUser().getId().equals(userId)) {
            List<Material> materials = conversation.getMaterials();
            for(Material material : materials) {
                s3StorageService.deleteFile(material.getFileKey());
            }
            
            conversationRepository.delete(conversation);
            board.setUpdatedAt(LocalDateTime.now());
            boardRepository.save(board); // update board updatedAt
        } else {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED,"Conversation isn't owned by this user");
        }
    }
}
