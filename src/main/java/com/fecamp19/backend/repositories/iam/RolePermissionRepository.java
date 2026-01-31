package com.fecamp19.backend.repositories.iam;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.fecamp19.backend.models.iam.RolePermission;
import com.fecamp19.backend.models.iam.RolePermissionPK;

@Repository
public interface RolePermissionRepository extends JpaRepository<RolePermission, RolePermissionPK> {
}
