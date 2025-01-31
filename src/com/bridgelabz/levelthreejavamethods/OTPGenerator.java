package com.bridgelabz.levelthreejavamethods;

import java.util.HashSet;
import java.util.Set;

public class OTPGenerator {

    // Method to generate a 6-digit OTP
    public static int generateOTP() {
        return 100000 + (int) (Math.random() * 900000);
    }

    // Method to check if all OTPs are unique
    public static boolean areUnique(int[] otps) {
        Set<Integer> uniqueSet = new HashSet<>();

        for (int otp : otps) {
            uniqueSet.add(otp);
        }

        return uniqueSet.size() == otps.length;
    }

    public static void main(String[] args) {
        int[] otpArray = new int[10];

        // Generate 10 OTPs
        for (int i = 0; i < 10; i++) {
            otpArray[i] = generateOTP();
        }

        // Display generated OTPs
        System.out.println("Generated OTPs:");
        for (int otp : otpArray) {
            System.out.println(otp);
        }

        // Validate uniqueness
        if (areUnique(otpArray)) {
            System.out.println("All OTPs are unique.");
        } else {
            System.out.println("Duplicate OTPs found!");
        }
    }
}

