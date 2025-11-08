package org.burkina.carnet.sante.entity;

import jakarta.persistence.*;
import java.io.Serializable;

@Entity
@Table(name = "user_role")
public class UserRole {

    @EmbeddedId
    private UserRoleId id;

    @ManyToOne
    @MapsId("userId")
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne
    @MapsId("role")
    @JoinColumn(name = "role")
    private Role roleEntity;

    public UserRoleId getId() { return id; }
    public void setId(UserRoleId id) { this.id = id; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

    public Role getRoleEntity() { return roleEntity; }
    public void setRoleEntity(Role roleEntity) { this.roleEntity = roleEntity; }
}

@Embeddable
class UserRoleId implements Serializable {
    private Integer userId;
    private String role;

    public Integer getUserId() { return userId; }
    public void setUserId(Integer userId) { this.userId = userId; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
}
