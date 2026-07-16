package dev.ncotic.lrpcs.repository;

import dev.ncotic.lrpcs.entity.Message;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.HashSet;

@Repository
public interface MessageRepository extends CrudRepository<Message, Long> {

    Message findByMessageId(long id);

    HashSet<Message> findAllByParentId(long parentId);

}
