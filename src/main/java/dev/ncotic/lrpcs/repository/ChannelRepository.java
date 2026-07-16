package dev.ncotic.lrpcs.repository;

import dev.ncotic.lrpcs.entity.ChannelNode;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.HashSet;

@Repository
public interface ChannelRepository extends CrudRepository<ChannelNode, Long> {

    ChannelNode findByChannelId(long channelId);

    HashSet<ChannelNode> findAllByShardId(long shardId);

    HashSet<ChannelNode> findAllByParentIdAndName(long parentId, String name);

}
