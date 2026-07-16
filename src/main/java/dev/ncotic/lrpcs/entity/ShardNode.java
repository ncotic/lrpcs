package dev.ncotic.lrpcs.entity;

import dev.ncotic.lrpcs.util.SUID;
import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Set;

@Entity
public class ShardNode extends Node {

    @Id
    private final long shardId = SUID.getNew();
    private String name;

    private long ownerId;

    @ElementCollection(fetch = FetchType.EAGER)
    private final Set<Long> members = new HashSet<>();

    public ShardNode(String name, long ownerId) {
        this.name = name;
        this.ownerId = ownerId;
        this.members.add(ownerId);
    }

    public ShardNode() {}

    public long getShardId() {
        return shardId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public long getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(long ownerId) {
        this.ownerId = ownerId;
    }

    public Set<Long> getMembers() {
        return members;
    }

    public void join(long userId) {
        members.add(userId);
    }

    public void leave(long userId) {
        members.remove(userId);
    }

//    public Set<User> getJoinedUserList() {
//        return joinedUserList;
//    }

}
