package utils;

import java.util.Random;

public class RandomDataGenerator {
    public static String generateEmail() {
        return "user" + System.currentTimeMillis() + "@test.com";
    }

    public static String generatePassword() {
        return "Pass" + new Random().nextInt(10000);
    }

    public static String generateName() {
        return "User" + new Random().nextInt(1000);
    }
}