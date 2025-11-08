package org.burkina.carnet.sante.dto;

import org.burkina.carnet.sante.entity.User;

/**
 * DTO pour les utilisateurs (sans le mot de passe)
 */
public class UserDTO {
    
    private Integer userId;
    private String username;
    private String systemId;
    private Integer personId;
    private String uuid;
    
    public UserDTO() {}
    
    public UserDTO(User user) {
        this.userId = user.getUserId();
        this.username = user.getUsername();
        this.systemId = user.getSystemId();
        this.personId = user.getPersonId();
        this.uuid = user.getUuid();
    }
    
    // Getters and Setters
    public Integer getUserId() { return userId; }
    public void setUserId(Integer userId) { this.userId = userId; }
    
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    
    public String getSystemId() { return systemId; }
    public void setSystemId(String systemId) { this.systemId = systemId; }
    
    public Integer getPersonId() { return personId; }
    public void setPersonId(Integer personId) { this.personId = personId; }
    
    public String getUuid() { return uuid; }
    public void setUuid(String uuid) { this.uuid = uuid; }
}

