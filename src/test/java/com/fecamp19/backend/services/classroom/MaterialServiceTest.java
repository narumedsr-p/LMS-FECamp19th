package com.fecamp19.backend.services.classroom;

import com.fecamp19.backend.enums.SUBJECT;
import com.fecamp19.backend.models.classroom.Classroom;
import com.fecamp19.backend.models.classroom.Material;
import com.fecamp19.backend.repositories.classroom.ClassroomRepository;
import com.fecamp19.backend.repositories.classroom.MaterialRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.web.server.ResponseStatusException;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.DeleteObjectRequest;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class MaterialServiceTest {

    @Mock
    private MaterialRepository materialRepository;
    @Mock
    private ClassroomRepository classroomRepository;
    @Mock
    private S3Client s3Client;

    @InjectMocks
    private MaterialService materialService;

    private MockMultipartFile mockFile;
    private Classroom mockClassroom;
    private Material mockMaterial;

    @BeforeEach
    void setUp() {
        mockFile = new MockMultipartFile(
                "file",
                "test-document.pdf",
                "application/pdf",
                "test content".getBytes()
        );

        mockClassroom = Classroom.builder().subject(SUBJECT.PHYSICS).build();
        mockClassroom.setId(10L);

        mockMaterial = Material.builder()
                .fileKey("12345-test.pdf")
                .classroom(mockClassroom)
                .build();
        mockMaterial.setId(1L);
    }

    @Test
    @DisplayName("Upload File: should call S3 putObject and return a string key")
    void uploadFileSuccess() throws IOException {
        String resultKey = materialService.uploadFile(mockFile);

        assertThat(resultKey).contains("test-document.pdf");
        verify(s3Client, times(1)).putObject(any(PutObjectRequest.class), any(RequestBody.class));
    }

    @Test
    @DisplayName("Create Classroom Material: should upload once and save multiple records for different Baans")
    void createClassroomMaterialSuccess() {
        List<Long> baanIds = List.of(1L, 2L);
        when(classroomRepository.findByBaanIdAndSubject(anyLong(), eq(SUBJECT.PHYSICS)))
                .thenReturn(Optional.of(mockClassroom));
        when(materialRepository.saveAll(anyList())).thenAnswer(invocation -> invocation.getArgument(0));

        List<Material> results = materialService.createClassroomMaterial(
                SUBJECT.PHYSICS, mockFile, baanIds, "Title", "Desc", "filename.pdf"
        );
        
        assertThat(results).hasSize(2);
        assertThat(results.get(0).getFileType()).isEqualTo("pdf");
        verify(s3Client, times(1)).putObject(any(PutObjectRequest.class), any(RequestBody.class));
        verify(materialRepository).saveAll(anyList());
    }

    @Test
    @DisplayName("Delete Material: should find material, delete from S3, then delete from DB")
    void deleteMaterialSuccess() {
        when(materialRepository.findById(1L)).thenReturn(Optional.of(mockMaterial));

        materialService.deleteMaterial(1L);

        verify(s3Client).deleteObject(any(DeleteObjectRequest.class));
        verify(materialRepository).deleteById(1L);
    }

    @Test
    @DisplayName("Find Material by Classroom: should throw exception if sortBy field is invalid")
    void findMaterialInvalidSortBy() {
        assertThatThrownBy(() -> 
            materialService.findMaterialByClassroomId(10L, 0, 10, "invalidField", "asc")
        )
        .isInstanceOf(ResponseStatusException.class)
        .hasMessageContaining("Invalid sortBy");
    }

    @Test
    @DisplayName("Key to URL: should format the S3 URL correctly")
    void keyToUrlFormatting() {
        String key = "my-file.zip";
        String expectedUrl = "https://fecamp19-bucket-materials.s3.ap-southeast-2.amazonaws.com/my-file.zip";
        
        String resultUrl = materialService.keyToUrl(key);
        
        assertThat(resultUrl).isEqualTo(expectedUrl);
    }
}