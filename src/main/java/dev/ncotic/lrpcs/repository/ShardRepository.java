package dev.ncotic.lrpcs.repository;

import dev.ncotic.lrpcs.entity.Shard;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ShardRepository extends CrudRepository<Shard, Long> {

    Shard findByShardId(Long shardId);

}
