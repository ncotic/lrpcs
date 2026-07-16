package dev.ncotic.lrpcs.entity;

import dev.ncotic.lrpcs.util.SUID;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import org.hibernate.annotations.PartitionKey;

import java.util.HashSet;

@Entity
public class Message {

    @Id
    private final long messageId = SUID.getNew();

    @PartitionKey
    private long parentId;

    private long userId;

    private String content;

    public Message(long parentId, long userId, String content) {
        this.parentId = parentId;
        this.userId = userId;
        this.content = content;
    }

    public Message() {}

    public long getMessageId() {
        return messageId;
    }

    public long getParentId() {
        return parentId;
    }

    public long getUserId() {
        return userId;
    }

    public String getContent() {
        return content;
    }

}
