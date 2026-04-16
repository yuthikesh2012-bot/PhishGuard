package com.example.phishguard;

public class DetectionEngine {
    public static String analyzeEmail(String email){
        email = email.toLowerCase();
        int score = 0;

        if(email.contains("urgent") || email.contains("verify")) score+=2;
        if(email.contains("bit.ly") || email.contains("click here")) score+=3;
        if(email.contains("password") || email.contains("otp")) score+=3;

        if(score>=6) return "Phishing";
        else if(score>=3) return "Suspicious";
        else return "Safe";
    }
}
