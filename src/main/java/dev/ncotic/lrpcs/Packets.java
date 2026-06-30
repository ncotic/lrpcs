package dev.ncotic.lrpcs;

public class Packets {

    public record RegisterRequest(String username, String password) {}

    public record IncomingMessage(String username, String message) {}
    public record OutgoingMessage(String username, String message) {}

}
