package dev.ncotic.lrpcs.network.request;

public class ChannelCreateRequest extends AuthorizedRequest {

    private String channelName;
    private long shardId;
    private long parentId;

    public String getChannelName() {
        return channelName;
    }

    public long getShardId() {
        return shardId;
    }

    public long getParentId() {
        return parentId;
    }

}
