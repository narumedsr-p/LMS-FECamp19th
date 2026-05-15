package com.fecamp19.backend.repositories.iam;

import com.fecamp19.backend.enums.ROLE;
import com.fecamp19.backend.models.iam.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);

    @Query("SELECT DISTINCT u FROM User u " +
           "LEFT JOIN FETCH u.roles ur " +
           "LEFT JOIN FETCH ur.role r " +
           "LEFT JOIN FETCH r.rolePermissions rp " +
           "LEFT JOIN FETCH rp.permission " +
           "WHERE u.username = :username")
    Optional<User> findByUsernameWithRoles(@Param("username") String username);

    @Query("SELECT DISTINCT u.staff.lineUserId FROM User u JOIN u.roles ur JOIN ur.role r " +
           "WHERE r.roleName = :role AND u.id <> :excludeUserId AND u.staff IS NOT NULL AND u.staff.lineUserId IS NOT NULL")
    List<String> findStaffLineIdsByRole(@Param("role") ROLE role, @Param("excludeUserId") Long excludeUserId);

    @Query("SELECT DISTINCT u FROM User u " +
           "LEFT JOIN FETCH u.roles ur " +
           "LEFT JOIN FETCH ur.role r " +
           "LEFT JOIN FETCH r.rolePermissions rp " +
           "LEFT JOIN FETCH rp.permission")
    List<User> findAllWithRoles();
}
