package dev.ncotic.lrpcs.util;

import java.util.HashMap;

public class Permissions {

    private final HashMap<String, Integer> permissions = new HashMap<>();;

    /*
        0 = false
        1 = parent
        2 = true
     */

    public Permissions() {
        permissions.put("create_node", 1);
        permissions.put("edit_node", 1);
        permissions.put("delete_node", 1);
    }

}
