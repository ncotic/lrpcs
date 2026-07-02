package dev.ncotic.lrpcs.network.websocket;

import org.springframework.web.socket.WebSocketSession;
import tools.jackson.databind.JsonNode;

public interface AbstractMessageHandler {
    void handle(JsonNode json, SocketDispatcher dispatcher, WebSocketSession session);
}
