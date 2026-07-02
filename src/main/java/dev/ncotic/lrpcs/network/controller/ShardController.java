package dev.ncotic.lrpcs.network.controller;

import dev.ncotic.lrpcs.entity.Session;
import dev.ncotic.lrpcs.entity.Shard;
import dev.ncotic.lrpcs.entity.User;
import dev.ncotic.lrpcs.network.Response;
import dev.ncotic.lrpcs.network.request.GenericShardRequest;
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

        } else return ResponseEntity.status(400).body(new Response(23));

    }

    @PostMapping("/shard/delete")
    public ResponseEntity<? extends Response> delete(@RequestBody GenericShardRequest request) {

        Session session = sessions.findBySessionKey(request.getSessionKey());

        if (session != null) {

            User user = session.getUser();
            Shard shard = shards.findByShardId(request.getShardId());

            if (shard.getOwner().equals(user)) {

                shards.delete(shard);

                return ResponseEntity.status(200).body(new Response(52));

            } else return ResponseEntity.status(400).body(new Response(63));

        } else return ResponseEntity.status(400).body(new Response(23));

    }
//
//    @PostMapping("/shard/join")
//    public ResponseEntity<? extends Response> join(@RequestBody GenericShardRequest request) {
//
//        Session session = sessions.findBySessionKey(request.getSessionKey());
//
//        if (session != null) {
//
//            User user = session.getUser();
//            Shard shard = shards.findByShardId(request.getShardId());
//
//            if (shard.getJoinedUserList().contains(user))
//                return ResponseEntity.status(400).body(new Response(61));
//
//            user.joinShard(shard);
//
//            return ResponseEntity.status(200).body(new Response(53));
//
//        } else return ResponseEntity.status(400).body(new Response(23));
//
//    }
//
//    @PostMapping("/shard/leave")
//    public ResponseEntity<? extends Response> leave(@RequestBody GenericShardRequest request) {
//
//        Session session = sessions.findBySessionKey(request.getSessionKey());
//
//        if (session != null) {
//
//            User user = session.getUser();
//
//            Shard shard = shards.findByShardId(request.getShardId());
//
//            if (shard.getJoinedUserList().contains(user)) {
//
//                user.leaveShard(shard);
//
//                return ResponseEntity.status(200).body(new Response(54));
//
//            } else return ResponseEntity.status(400).body(new Response(62));
//
//        } else return ResponseEntity.status(400).body(new Response(23));
//
//    }

}
