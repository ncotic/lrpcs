package dev.ncotic.lrpcs.entity;

import dev.ncotic.lrpcs.util.SUID;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

import java.util.List;

@Entity
public class User {

    @Id
    private final Long userId = SUID.getNew();
    private String username;
    private String password;

    @OneToMany(mappedBy = "user")
    private List<Session> sessionList;

    @OneToMany(mappedBy = "user")
    private List<Shard> shardList;

    public User(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public User() {}

    public Long getUserId() {
        return userId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public List<Session> getSessionList() {
        return sessionList;
    }

    public void setSessionList(List<Session> sessionList) {
        this.sessionList = sessionList;
    }

    public List<Shard> getShardList() {
        return shardList;
    }

    public void setShardList(List<Shard> shardList) {
        this.shardList = shardList;
    }

}