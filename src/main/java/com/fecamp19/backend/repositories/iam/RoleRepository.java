package com.fecamp19.backend.repositories.iam;

import com.fecamp19.backend.models.iam.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RoleRepository extends JpaRepository<Role, Long> {
}
