package dev.ncotic.lrpcs.entity;

import dev.ncotic.lrpcs.util.SUID;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import org.hibernate.annotations.PartitionKey;

@Entity
public class Message {

    @Id
    private final Long id = SUID.getNew();

    @PartitionKey
    private Long shardId;

    public Message(Long shardId) {
        this.shardId = shardId;
    }

    public Message() {}

    public Long getId() {
        return id;
    }

}
