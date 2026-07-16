package dev.ncotic.lrpcs.network.controller;

import dev.ncotic.lrpcs.entity.ChannelNode;
import dev.ncotic.lrpcs.entity.Session;
import dev.ncotic.lrpcs.entity.ShardNode;
import dev.ncotic.lrpcs.network.Response;
import dev.ncotic.lrpcs.network.request.ChannelCreateRequest;
import dev.ncotic.lrpcs.network.request.GenericChannelRequest;
import dev.ncotic.lrpcs.repository.ChannelRepository;
import dev.ncotic.lrpcs.repository.MessageRepository;
import dev.ncotic.lrpcs.repository.SessionRepository;
import dev.ncotic.lrpcs.repository.ShardRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@Controller
public class ChannelController {

    private final ChannelRepository channels;
    private final SessionRepository sessions;
    private final ShardRepository shards;
    private final MessageRepository messages;

    public ChannelController(ChannelRepository channels, SessionRepository sessions, ShardRepository shards, MessageRepository messages) {
        this.channels = channels;
        this.sessions = sessions;
        this.shards = shards;
        this.messages = messages;
    }

    @PostMapping("/channel/create")
    public ResponseEntity<? extends Response> create(@RequestBody ChannelCreateRequest request) {
        Session session = sessions.findBySessionKey(request.getSessionKey());

        if (session == null)
            return ResponseEntity.status(400).body(new Response(23));

        ShardNode shard = shards.findByShardId(request.getShardId());

        if (shard == null || !shard.getMembers().contains(session.getUser().getUserId()))
            return ResponseEntity.status(400).body(new Response(60));

        if (request.getChannelName() == null || request.getChannelName().isEmpty())
            return ResponseEntity.status(400).body(new Response(0));

        if (request.getChannelName().length() > 32)
            return ResponseEntity.status(400).body(new Response(1));

        if (request.getParentId() != 0) {
            ChannelNode parent = channels.findByChannelId(request.getParentId());
            if (parent == null) return ResponseEntity.status(400).body(new Response(80));

            if (parent.getShardId() != shard.getShardId())
                return ResponseEntity.status(400).body(new Response(80));

            if (!channels.findAllByParentIdAndName(parent.getChannelId(), request.getChannelName()).isEmpty())
                return ResponseEntity.status(400).body(new Response(81));
        }

        ChannelNode channel = new ChannelNode(request.getChannelName(), session.getUser().getUserId(), shard.getShardId(), request.getParentId());

        channels.save(channel);
        return ResponseEntity.status(200).body(new Response(71));
    }

    @PostMapping("/channel/messages")
    public ResponseEntity<? extends Response> getMessages(@RequestBody GenericChannelRequest request) {
        Session session = sessions.findBySessionKey(request.getSessionKey());

        if (session == null)
            return ResponseEntity.status(400).body(new Response(23));

        IO.println(request);

        ChannelNode channel = channels.findByChannelId(request.getChannelId());

        if (channel == null)
            return ResponseEntity.status(400).body(new Response(60));

        ShardNode shard = shards.findByShardId(channel.getShardId());

        if (shard == null || !shard.getMembers().contains(session.getUser().getUserId()))
            return ResponseEntity.status(400).body(new Response(60));

        return ResponseEntity.status(200).body(new Response(75, "messages", messages.findAllByParentId(channel.getChannelId())));
    }

}
