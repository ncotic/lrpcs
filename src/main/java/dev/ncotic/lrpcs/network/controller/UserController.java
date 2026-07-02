package dev.ncotic.lrpcs.network.controller;

import dev.ncotic.lrpcs.entity.Session;
import dev.ncotic.lrpcs.entity.User;
import dev.ncotic.lrpcs.network.request.AuthorizedRequest;
import dev.ncotic.lrpcs.network.request.LoginRequest;
import dev.ncotic.lrpcs.network.Response;
import dev.ncotic.lrpcs.repository.SessionRepository;
import dev.ncotic.lrpcs.repository.UserRepository;
import dev.ncotic.lrpcs.util.MD5;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.Objects;

@Controller
public class UserController {

    private SessionRepository sessions;
    private UserRepository users;

    @Autowired
    public UserController(SessionRepository sessions, UserRepository users) {

        this.sessions = sessions;
        this.users = users;

    }

    @PostMapping("/account/register")
    public ResponseEntity<? extends Response> register(@RequestBody LoginRequest request) {

        if (request.getUsername() == null || request.getPassword() == null || request.getUsername().isEmpty() || request.getPassword().isEmpty())
            return ResponseEntity.status(400).body(new Response(22));

        if (this.users.getByUsername(request.getUsername()) != null)
            return ResponseEntity.status(400).body(new Response(21));

        User user = new User(request.getUsername(), MD5.hashString(request.getPassword()));
        this.users.save(user);

        return ResponseEntity.status(200).body(new Response(11));

    }

    @PostMapping("/account/login")
    public ResponseEntity<? extends Response> login(@RequestBody LoginRequest request) {

        if (request.getUsername() == null || request.getPassword() == null || request.getUsername().isEmpty() || request.getPassword().isEmpty())
            return ResponseEntity.status(400).body(new Response(22));

        User user = this.users.getByUsername(request.getUsername());

        if (user == null || !Objects.equals(user.getPassword(), MD5.hashString(request.getPassword())))
            return ResponseEntity.status(400).body(new Response(22));

        Session session = new Session(user);
        sessions.save(session);

        return ResponseEntity.status(200).body(new Response(12, "user_id", user.getUserId(), "session_key", session.getSessionKey()));

    }

    @PostMapping("/account/logout")
    public ResponseEntity<? extends Response> logOut(@RequestBody AuthorizedRequest request) {

        if (sessions.findBySessionKey(request.getSessionKey()) != null) {

            sessions.removeSessionBySessionKey(request.getSessionKey());
            return ResponseEntity.status(200).body(new Response(23));

        }

        return ResponseEntity.status(400).body(new Response(13));

    }

}
