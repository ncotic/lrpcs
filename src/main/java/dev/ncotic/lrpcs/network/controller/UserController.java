package dev.ncotic.lrpcs.network.controller;

import dev.ncotic.lrpcs.entity.Session;
import dev.ncotic.lrpcs.entity.User;
import dev.ncotic.lrpcs.network.request.AuthorizedRequest;
import dev.ncotic.lrpcs.network.request.LoginRequest;
import dev.ncotic.lrpcs.network.Response;
import dev.ncotic.lrpcs.repository.SessionRepository;
import dev.ncotic.lrpcs.repository.ShardRepository;
import dev.ncotic.lrpcs.repository.UserRepository;
import dev.ncotic.lrpcs.util.MD5;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.Objects;
import java.util.Set;

@Controller
public class UserController {

    private SessionRepository sessions;
    private ShardRepository shards;
    private UserRepository users;

    @Autowired
    public UserController(SessionRepository sessions, ShardRepository shards, UserRepository users) {
        this.sessions = sessions;
        this.shards = shards;
        this.users = users;
    }

    @PostMapping("/user/create")
    public ResponseEntity<? extends Response> create(@RequestBody LoginRequest request) {
        if (request.getUsername() == null || request.getPassword() == null || request.getUsername().isEmpty() || request.getPassword().isEmpty())
            return ResponseEntity.status(400).body(new Response(22));

        if (this.users.getByUsername(request.getUsername()) != null)
            return ResponseEntity.status(400).body(new Response(21));

        User user = new User(request.getUsername(), MD5.hashString(request.getPassword()));
        this.users.save(user);

        return ResponseEntity.status(200).body(new Response(11));
    }

    @PostMapping("/user/delete")
    public ResponseEntity<? extends Response> delete(@RequestBody AuthorizedRequest request) {
        Session session = sessions.findBySessionKey(request.getSessionKey());

        if (session == null)
            return ResponseEntity.status(400).body(new Response(23));

        User user = session.getUser();

        sessions.deleteAllSessionsByUser(user);
        shards.deleteAllByOwnerId(user.getUserId());
        users.delete(user);

        return ResponseEntity.status(200).body(new Response(12));
    }

    @PostMapping("/user/login")
    public ResponseEntity<? extends Response> login(@RequestBody LoginRequest request) {
        if (request.getUsername() == null || request.getPassword() == null || request.getUsername().isEmpty() || request.getPassword().isEmpty())
            return ResponseEntity.status(400).body(new Response(22));

        User user = this.users.getByUsername(request.getUsername());

        if (user == null || !Objects.equals(user.getPassword(), MD5.hashString(request.getPassword())))
            return ResponseEntity.status(400).body(new Response(22));

        Session session = new Session(user);

        if (sessions.findAllByUser(user).size() >= 9) {
            sessions.findTopByUserOrderByCreatedAtAsc(user).ifPresent(sessions::delete);
        }

        sessions.save(session);

        return ResponseEntity.status(200).body(new Response(13, "username", user.getUsername(), "userId", user.getUserId(), "sessionKey", session.getSessionKey()));
    }

    @PostMapping("/user/logout")
    public ResponseEntity<? extends Response> logOut(@RequestBody AuthorizedRequest request) {
        if (sessions.findBySessionKey(request.getSessionKey()) == null)
            return ResponseEntity.status(400).body(new Response(23));

        sessions.deleteSessionBySessionKey(request.getSessionKey());
        return ResponseEntity.status(200).body(new Response(14));
    }

    @PostMapping("/user/shards")
    public ResponseEntity<? extends Response> getShards(@RequestBody AuthorizedRequest request) {
        Session session = sessions.findBySessionKey(request.getSessionKey());

        if (session == null)
            return ResponseEntity.status(400).body(new Response(23));

        return ResponseEntity.status(200).body(new Response(15, "shards", shards.findAllByMembersContaining(session.getUser().getUserId())));
    }

}
