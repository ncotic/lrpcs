package dev.ncotic.lrpcs.network.controller;

import dev.ncotic.lrpcs.entity.Session;
import dev.ncotic.lrpcs.entity.User;
import dev.ncotic.lrpcs.network.Response;
import dev.ncotic.lrpcs.network.request.MessageRequest;
import dev.ncotic.lrpcs.repository.SessionRepository;
import dev.ncotic.lrpcs.repository.ShardRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class MessageController {

    private ShardRepository shards;
    private SessionRepository sessions;

    public MessageController(ShardRepository shards, SessionRepository sessions) {

        this.shards = shards;
        this.sessions = sessions;

    }

    @PostMapping("/message/{shard_id}")
    @SendTo("/shard/{shard_id}")
    public ResponseEntity<? extends Response> message(MessageRequest request) {

        Session session = sessions.findBySessionKey(request.getSessionKey());

//        if (session != null) {
//            User user = session.getUser();
//            if user.
//        }

        return ResponseEntity.status(200).body(new Response(31, "message", request.getMessage()));

    }

}