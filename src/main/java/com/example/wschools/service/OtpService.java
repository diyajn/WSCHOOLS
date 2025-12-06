package com.example.wschools.service;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.stereotype.Service;

@Service
public class OtpService {
	
//	Map<String, Integer> → A data structure that stores key-value pairs.
//	Key = email (String)
//	Value = otp (Integer)
    private Map<String, Integer> otpStorage = new ConcurrentHashMap<>();

    public void storeOtp(String email, int otp) {
        otpStorage.put(email, otp);
    }

    public Integer getOtp(String email) {
        return otpStorage.get(email);
    }

    public void removeOtp(String email) {
        otpStorage.remove(email);
    }
}




