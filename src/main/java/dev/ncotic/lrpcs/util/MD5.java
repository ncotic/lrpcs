package dev.ncotic.lrpcs.util;

import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class MD5 {

    public static String hashString(String input) {

        try {

            MessageDigest md = MessageDigest.getInstance("MD5");
            byte[] messageDigest = md.digest(input.getBytes(StandardCharsets.UTF_8));
            StringBuilder hashText = new StringBuilder(new BigInteger(1, messageDigest).toString(16));

            while (hashText.length() < 32) {

                hashText.insert(0, "0");

            }

            return hashText.toString();

        } catch (NoSuchAlgorithmException e) {

            throw new RuntimeException(e);

        }

    }

    public static String hashLong(Long input) {

        try {

            MessageDigest md = MessageDigest.getInstance("MD5");
            ByteBuffer buffer = ByteBuffer.allocate(Long.BYTES);
            buffer.putLong(input);
            byte[] messageDigest = md.digest(buffer.array());
            StringBuilder hashText = new StringBuilder(new BigInteger(1, messageDigest).toString(16));

            while (hashText.length() < 32) {
                hashText.insert(0, "0");
            }

            return hashText.toString();

        } catch (NoSuchAlgorithmException e) {

            throw new RuntimeException(e);

        }

    }

}
