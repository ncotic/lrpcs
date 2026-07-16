package dev.ncotic.lrpcs.repository;

import dev.ncotic.lrpcs.entity.Session;
import dev.ncotic.lrpcs.entity.User;
import jakarta.transaction.Transactional;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.HashSet;
import java.util.Optional;

@Repository
public interface SessionRepository extends CrudRepository<Session, Long> {

    Session findBySessionKey(String sessionKey);

    HashSet<Session> findAllByUser(User user);

    Optional<Session> findTopByUserOrderByCreatedAtAsc(User user);

    @Transactional
    void deleteSessionBySessionKey(String sessionKey);

    @Transactional
    void deleteAllSessionsByUser(User user);

}
