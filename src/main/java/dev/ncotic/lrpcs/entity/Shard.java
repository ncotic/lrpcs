package dev.ncotic.lrpcs.entity;

import dev.ncotic.lrpcs.util.SUID;
import jakarta.persistence.*;

import java.util.Set;

@Entity
public class Shard {

    @Id
    private final Long shardId = SUID.getNew();
    private String name;

    @ManyToOne
    @JoinColumn(name = "owner")
    private User owner;

    @OneToMany(mappedBy = "shard")
    private Set<Message> messageList;

//    @ManyToMany(mappedBy = "users")
//    private Set<User> joinedUserList;

    public Shard(String name, User owner) {

        this.name = name;
        this.owner = owner;

    }

    public Shard() {}

    public Long getShardId() {
        return shardId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public User getOwner() {
        return owner;
    }

    public void setOwner(User owner) {
        this.owner = owner;
    }

//    public Set<User> getJoinedUserList() {
//        return joinedUserList;
//    }

}
