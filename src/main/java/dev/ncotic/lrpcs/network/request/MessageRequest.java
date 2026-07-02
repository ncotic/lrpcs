package dev.ncotic.lrpcs.network.request;

public class MessageRequest extends AuthorizedRequest {

    private Long shardId;
    private String message;

    public Long getShardId() {
        return shardId;
    }

    public String getMessage() {
        return message;
    }

}
