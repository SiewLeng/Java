// https://www.hackerrank.com/challenges/java-md5/problem?isFullScreen=true

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Scanner;

public class Solution_11 {
    public static String formatHex(byte[] digest) {
        StringBuilder hexString = new StringBuilder();
        for (byte b : digest) {
            String hex = Integer.toHexString(0xff & b);
            if (hex.length() == 1) hexString.append('0');
            hexString.append(hex);
        }
        return hexString.toString();
    }
    public static String md5Hex(String input) {
        try {
            MessageDigest md = MessageDigest.getInstance("MD5");
            byte[] digest = md.digest(input.getBytes(StandardCharsets.US_ASCII));
            return formatHex(digest);
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("MD5 algorithm not available", e);
        }
    }

    public static void main(String[] args) {
       try(Scanner sc = new Scanner(System.in)) {
            String input = sc.next();
            String hashedString = md5Hex(input);
            System.out.println(hashedString);
       } catch (Exception e) {
       }
    }
}