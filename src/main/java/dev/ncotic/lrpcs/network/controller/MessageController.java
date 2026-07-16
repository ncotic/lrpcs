package dev.ncotic.lrpcs.network.controller;

import dev.ncotic.lrpcs.entity.*;
import dev.ncotic.lrpcs.network.Response;
import dev.ncotic.lrpcs.network.request.MessageRequest;
import dev.ncotic.lrpcs.repository.*;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@Controller
public class MessageController {

    private MessageRepository messages;
    private ShardRepository shards;
    private ChannelRepository channels;
    private SessionRepository sessions;

    public MessageController(MessageRepository messages, ShardRepository shards, ChannelRepository channels, SessionRepository sessions) {
        this.messages = messages;
        this.shards = shards;
        this.channels = channels;
        this.sessions = sessions;
    }

    @PostMapping("/message/send")
    public ResponseEntity<? extends Response> send(@RequestBody MessageRequest request) {
        Session session = sessions.findBySessionKey(request.getSessionKey());

        if (session == null)
            return ResponseEntity.status(400).body(new Response(23));

        ChannelNode channel = channels.findByChannelId(request.getParentId());

        if (channel == null) return ResponseEntity.status(400).body(new Response(60));

        ShardNode shard = shards.findByShardId(channel.getShardId());

        if (!shard.getMembers().contains(session.getUser().getUserId())) return ResponseEntity.status(400).body(new Response(62));

        Message message = new Message(request.getParentId(), session.getUser().getUserId(), request.getMessage());

        messages.save(message);
        return ResponseEntity.status(200).body(new Response(31));
    }

}