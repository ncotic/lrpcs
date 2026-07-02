package dev.ncotic.lrpcs.network.websocket.handler;

import dev.ncotic.lrpcs.network.websocket.AbstractMessageHandler;
import dev.ncotic.lrpcs.network.websocket.SocketDispatcher;
import org.springframework.web.socket.WebSocketSession;
import tools.jackson.databind.JsonNode;

public class ConnectHandler implements AbstractMessageHandler {

    @Override
    public void handle(JsonNode json, SocketDispatcher dispatcher, WebSocketSession session) {

        json.get("sessionKey").asString();

    }

}
