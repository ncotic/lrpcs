package dev.ncotic.lrpcs.network.controller;

import dev.ncotic.lrpcs.entity.Session;
import dev.ncotic.lrpcs.entity.ShardNode;
import dev.ncotic.lrpcs.entity.User;
import dev.ncotic.lrpcs.network.Response;
import dev.ncotic.lrpcs.network.request.GenericShardRequest;
import dev.ncotic.lrpcs.network.request.ShardCreateRequest;
import dev.ncotic.lrpcs.repository.ChannelRepository;
import dev.ncotic.lrpcs.repository.SessionRepository;
import dev.ncotic.lrpcs.repository.ShardRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@Controller
public class ShardController {

    private ShardRepository shards;
    private ChannelRepository channels;
    private SessionRepository sessions;

    @Autowired
    public ShardController(ShardRepository shards, ChannelRepository channels, SessionRepository sessions) {
        this.shards = shards;
        this.channels = channels;
        this.sessions = sessions;
    }

    @PostMapping("/shard/create")
    public ResponseEntity<? extends Response> create(@RequestBody ShardCreateRequest request) {
        Session session = sessions.findBySessionKey(request.getSessionKey());

        if (session == null)
            return ResponseEntity.status(400).body(new Response(23));

        if (request.getShardName() == null || request.getShardName().isEmpty())
            return ResponseEntity.status(400).body(new Response(0));

        if (request.getShardName().length() > 32)
            return ResponseEntity.status(400).body(new Response(1));

        ShardNode shard = new ShardNode(request.getShardName(), session.getUser().getUserId());
        shards.save(shard);
        return ResponseEntity.status(200).body(new Response(51));
    }

    @PostMapping("/shard/delete")
    public ResponseEntity<? extends Response> delete(@RequestBody GenericShardRequest request) {
        Session session = sessions.findBySessionKey(request.getSessionKey());

        if (session == null)
            return ResponseEntity.status(400).body(new Response(23));

        User user = session.getUser();
        ShardNode shard = shards.findByShardId(request.getShardId());

        if (shard.getOwnerId() == user.getUserId()) {
            shards.delete(shard);
            return ResponseEntity.status(200).body(new Response(52));
        } else return ResponseEntity.status(400).body(new Response(62));
    }

    @PostMapping("/shard/channels")
    public ResponseEntity<? extends Response> getChannels(@RequestBody GenericShardRequest request) {
        Session session = sessions.findBySessionKey(request.getSessionKey());

        if (session == null)
            return ResponseEntity.status(400).body(new Response(23));

        ShardNode shard = shards.findByShardId(request.getShardId());

        if (shard == null || !shard.getMembers().contains(session.getUser().getUserId()))
            return ResponseEntity.status(400).body(new Response(60));

        return ResponseEntity.status(200).body(new Response(55, "channels", channels.findAllByShardId(shard.getShardId())));
    }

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
