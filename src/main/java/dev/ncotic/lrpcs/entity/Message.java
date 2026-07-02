package dev.ncotic.lrpcs.entity;

import dev.ncotic.lrpcs.util.SUID;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import org.hibernate.annotations.PartitionKey;

@Entity
public class Message {

    @Id
    private final Long id = SUID.getNew();

    @PartitionKey
    @ManyToOne
    @JoinColumn(name = "shard")
    private Shard shard;

    public Message(Shard shard) {

        this.shard = shard;

    }

    public Message() {}

    public Long getId() {
        return id;
    }

}
