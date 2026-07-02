package dev.ncotic.lrpcs.network.websocket;

import dev.ncotic.lrpcs.network.websocket.handler.ConnectHandler;

import java.util.HashMap;

public class Dispatchers {

    private static final HashMap<Integer, AbstractMessageHandler> handlers = new HashMap<>();
    static {
        handlers.put(0, new ConnectHandler());
    }

    public static AbstractMessageHandler getHandler(int type) {
        return handlers.get(type);
    }

}
