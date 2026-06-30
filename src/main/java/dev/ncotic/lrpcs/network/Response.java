package dev.ncotic.lrpcs.network;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class Response {

    private int type;
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private Map<Object, Object> data;

    public Response(int type, Object... data) {
        this.type = type;
        if (data.length % 2 != 0 || data.length == 0) {
            return;
        }
        this.data = new HashMap<>();
        IO.println("Data: " + Arrays.toString(data));
        for (int i = 0; i < data.length; i += 2) {
            this.data.put(data[i], data[i + 1]);
        }
    }

    public int getType() {
        return type;
    }

    public Map<Object, Object> getData() {
        return data;
    }

}
