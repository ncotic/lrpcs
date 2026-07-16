package dev.ncotic.lrpcs.util;

import java.util.HashMap;

public class ShardPermissions {

    private final HashMap<String, Integer> permissions = new HashMap<>();

    public ShardPermissions() {
        permissions.put("bypass_channel_permissions", 1);
    }

    public int getPermission(String permission) {
        return permissions.getOrDefault(permission, 0);
    }

    public void setPermission(String permission, int value) {
        permissions.put(permission, value);
    }

}
