package dev.ncotic.lrpcs.websocket.controller;

public class Packets {
    public record IncomingMessage(String username, String message) {}
    public record OutgoingMessage(String username, String message) {}
}
