package com.fecamp19.backend.repositories.iam;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.fecamp19.backend.models.iam.UserRole;
import com.fecamp19.backend.models.iam.UserRolePK;

@Repository
public interface UserRoleRepository extends JpaRepository<UserRole, UserRolePK> {
}
