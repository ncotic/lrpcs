package dev.ncotic.lrpcs.entity;

import dev.ncotic.lrpcs.util.SUID;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import org.hibernate.annotations.PartitionKey;

@Entity
public class ChannelNode extends Node {

    @Id
    private final long channelId = SUID.getNew();
    private String name;
    private long ownerId;

    @PartitionKey
    private long shardId;

    private long parentId;

    public ChannelNode(String name, long ownerId, long shardId, long parentId) {
        this.name = name;
        this.ownerId = ownerId;
        this.shardId = shardId;
        this.parentId = parentId;
    }

    public ChannelNode() {

    }

    public long getChannelId() {
        return channelId;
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

    public long getShardId() {
        return shardId;
    }

    public long getParentId() {
        return parentId;
    }

}
