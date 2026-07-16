package dev.ncotic.lrpcs.repository;

import dev.ncotic.lrpcs.entity.ShardNode;
import jakarta.transaction.Transactional;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.Set;

@Repository
public interface ShardRepository extends CrudRepository<ShardNode, Long> {

    ShardNode findByShardId(long shardId);

    @Transactional
    void deleteAllByOwnerId(long ownerId);

    Set<ShardNode> findAllByMembersContaining(long memberId);

}
