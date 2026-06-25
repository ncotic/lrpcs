package dev.ncotic.lrpcs.websocket.controller;

import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;

@Controller
public class MessageController {
    @MessageMapping("/message")
    @SendTo("/shard/1")
    public Packets.OutgoingMessage message(Packets.IncomingMessage message) {
        IO.println(message);
        return new Packets.OutgoingMessage(message.username(), message.message());
    }
}
