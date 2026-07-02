package dev.ncotic.lrpcs.network.websocket;

import dev.ncotic.lrpcs.repository.SessionRepository;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketSession;
import org.springframework.web.socket.handler.TextWebSocketHandler;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.json.JsonMapper;

import java.util.concurrent.ConcurrentHashMap;

@Component
public class SocketDispatcher extends TextWebSocketHandler {

    private final ConcurrentHashMap<String, WebSocketSession> socketSessions = new ConcurrentHashMap<>();

    private SessionRepository sessions;
    private JsonMapper mapper;

    public SocketDispatcher(SessionRepository sessions, JsonMapper mapper) {
        this.sessions = sessions;
        this.mapper = mapper;
    }

    @Override
    protected void handleTextMessage(WebSocketSession session, TextMessage message) {

        JsonNode node = mapper.readTree(message.getPayload());

        int op = node.get("op").asInt();
        Dispatchers.getHandler(op).handle(node, this, session);

    }

    public void attemptLogin(String sessionKey, WebSocketSession session) {

        if (sessions.findBySessionKey(sessionKey) == null) return;

        socketSessions.put(sessionKey, session);

    }

}
