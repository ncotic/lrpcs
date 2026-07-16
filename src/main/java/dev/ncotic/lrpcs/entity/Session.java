package dev.ncotic.lrpcs.entity;

import dev.ncotic.lrpcs.util.MD5;
import dev.ncotic.lrpcs.util.SUID;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

import java.util.concurrent.TimeUnit;

@Entity
public class Session {

    // DO NOT GIVE THE SESSION KEY TO ANYONE. IT PROVIDES NO SECURITY.

    @Id
    private final String sessionKey = MD5.hashLong(SUID.getNew());
    private final long createdAt = System.currentTimeMillis();
    private long expiresAt = System.currentTimeMillis() + TimeUnit.HOURS.toMillis(2);

    @ManyToOne
    @JoinColumn(name = "user")
    private User user;

    public Session(User user) {
        this.user = user;
    }

    public Session() {}

    public String getSessionKey() {
        return sessionKey;
    }

    public long getCreatedAt() {
        return createdAt;
    }

    public long getExpiresAt() {
        return expiresAt;
    }

    public void updateExpiry() {
        this.expiresAt = System.currentTimeMillis() + TimeUnit.HOURS.toMillis(2);
    }

    public User getUser() {
        return user;
    }

}
