package dev.ncotic.lrpcs.entity;

import dev.ncotic.lrpcs.util.SUID;
import jakarta.persistence.*;

import java.util.Set;

@Entity
public class User {

    @Id
    private final long userId = SUID.getNew();
    private String username;
    private String password;

    /*
        TODO for permissions of users
         eg stuff like an owner role which allows full control of the server
         maybe stuff like admin for being able to handle user stuff like invalidating all sessions

         maybe store it as a string and allow custom roles to be defined with specific permissions,
         could build some sort of parsed system for that
     */

    @OneToMany(mappedBy = "user")
    private Set<Session> sessionList;

    // broken while working on the shards

    public User(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public User() {}

    public long getUserId() {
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

    public Set<Session> getSessionList() {
        return sessionList;
    }

//    public Set<Shard> getJoinedShardList() {
//        return joinedShardList;
//    }
//
//    public void joinShard(Shard shard) {
//        joinedShardList.add(shard);
//    }
//
//    public void leaveShard(Shard shard) {
//        joinedShardList.remove(shard);
//    }

}