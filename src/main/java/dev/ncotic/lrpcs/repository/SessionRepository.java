package dev.ncotic.lrpcs.repository;

import dev.ncotic.lrpcs.entity.Session;
import dev.ncotic.lrpcs.entity.User;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SessionRepository extends CrudRepository<Session, Long> {

    Session findBySessionKey(String sessionKey);

    List<Session> findByUser(User user);

    void removeSessionBySessionKey(String sessionKey);

    void removeAllSessionsByUser(User user);

}
