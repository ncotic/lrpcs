package dev.ncotic.lrpcs.util;

import java.util.Random;

// Stupid Unique Identifier (patent pending)
public class SUID {

    private static final Random random = new Random();

    private static long previousTime;
    private static int counter;

    public static long getNew() {

        long time = System.currentTimeMillis();

        if (time != previousTime) counter = 0;

        long id = Long.parseLong(time + "" + counter + "" + random.nextInt(100, 999));
        counter++;

        previousTime = time;

        return id;

    }

}
