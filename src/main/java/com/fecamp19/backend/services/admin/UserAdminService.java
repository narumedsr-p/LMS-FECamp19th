package com.fecamp19.backend.services.admin;

import com.fecamp19.backend.dtos.admin.request.ChangePasswordUserRequestDTO;
import com.fecamp19.backend.dtos.admin.request.CreateUserRequestDTO;
import com.fecamp19.backend.dtos.admin.response.ChangePasswordUserResponseDTO;
import com.fecamp19.backend.dtos.admin.response.CreateUserResponseDTO;
import com.fecamp19.backend.models.iam.User;
import com.fecamp19.backend.repositories.iam.CamperRepository;
import com.fecamp19.backend.repositories.iam.StaffRepository;
import com.fecamp19.backend.repositories.iam.UserRepository;
import com.fecamp19.backend.repositories.iam.UserRoleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class UserAdminService {
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private CamperRepository camperRepository;

    @Autowired
    private StaffRepository staffRepository;

    @Autowired
    private UserRoleRepository userRoleRepository;

    public ChangePasswordUserResponseDTO changePassword(Long user_id,String new_password) {
        User user = userRepository.findById(user_id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
        user.setPassword(new_password);
        userRepository.save(user);
        return new ChangePasswordUserResponseDTO("success",user_id);
    }

    // TODO
    public CreateUserResponseDTO createUser(CreateUserRequestDTO dto) {
        return null;
    }
}
