package com.vvts.utiles;

import java.util.Random;

/**
 * @auther: Hari Poudel
 
 */
public class RandomCodeGenerator {

    public String generateRandomCode(int length) {
//        String alphanumeric = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789"; // Possible characters in the code
        String alphanumeric = "0123456789"; // Possible characters in the code
        Random random = new Random();
        StringBuilder codeBuilder = new StringBuilder(length);
        for (int i = 0; i < length; i++) {
            int index = random.nextInt(alphanumeric.length());
            codeBuilder.append(alphanumeric.charAt(index));
        }
        return codeBuilder.toString();
    }

}
