package com.yourgroupname.authblanksourcecode.models;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Column;
import jakarta.persistence.Table;

@Entity
@Table(name = "usertable")
public class UserObj {

    @Id
    @Column(name = "username", nullable = false, unique = true)
    private String username;

    @Column(name = "password", nullable = false)
    private String password;

    @Column(name = "admin", nullable = false)
    private boolean admin;

    @Column(name = "is_user", nullable = false)
    private boolean user;

    @Column(name = "moderator", nullable = false)
    private boolean moderator;

    public UserObj() {}

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public boolean isAdmin() { return admin; }
    public void setAdmin(boolean admin) { this.admin = admin; }

    public boolean isUser() { return user; }
    public void setUser(boolean user) { this.user = user; }

    public boolean isModerator() {
        return moderator;
    }

    public void setModerator(boolean moderator) {
        this.moderator = moderator;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("UserObj{");
        sb.append("username=").append(username);
        sb.append(", password=").append(password);
        sb.append(", admin=").append(admin);
        sb.append(", user=").append(user);
        sb.append(", moderator=").append(moderator);
        sb.append('}');
        return sb.toString();
    }
}
