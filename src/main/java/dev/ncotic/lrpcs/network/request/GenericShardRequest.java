package dev.ncotic.lrpcs.network.request;

public class GenericShardRequest extends AuthorizedRequest {

    private long shardId;

    public long getShardId() {
        return shardId;
    }

}
