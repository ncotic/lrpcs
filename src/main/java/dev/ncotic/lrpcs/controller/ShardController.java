package dev.ncotic.lrpcs.controller;

import dev.ncotic.lrpcs.entity.Session;
import dev.ncotic.lrpcs.entity.Shard;
import dev.ncotic.lrpcs.network.Response;
import dev.ncotic.lrpcs.network.request.ShardCreateRequest;
import dev.ncotic.lrpcs.repository.SessionRepository;
import dev.ncotic.lrpcs.repository.ShardRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@Controller
public class ShardController {

    private SessionRepository sessions;
    private ShardRepository shards;

    @Autowired
    public ShardController(SessionRepository sessions, ShardRepository shards) {
        this.sessions = sessions;
        this.shards = shards;
    }

    @PostMapping("/shard/create")
    public ResponseEntity<? extends Response> create(@RequestBody ShardCreateRequest request) {
        Session session = sessions.findBySessionKey(request.getSessionKey());

        if (session != null) {
            Shard shard = new Shard(request.getShardName(), session.getUser());
            shards.save(shard);
            return ResponseEntity.status(200).body(new Response(51));
        }

        return ResponseEntity.status(400).body(new Response(61));
    }

}
