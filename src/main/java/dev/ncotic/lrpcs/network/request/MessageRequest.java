package dev.ncotic.lrpcs.network.request;

public class MessageRequest extends AuthorizedRequest {

    private long parentId;
    private String message;

    public long getParentId() {
        return parentId;
    }

    public String getMessage() {
        return message;
    }

}
