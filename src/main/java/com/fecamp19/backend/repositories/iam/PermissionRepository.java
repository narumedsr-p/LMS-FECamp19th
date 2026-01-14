package com.fecamp19.backend.repositories.iam;

import com.fecamp19.backend.models.iam.Permission;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PermissionRepository extends JpaRepository<Permission, Long> {
}
