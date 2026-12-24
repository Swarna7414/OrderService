package com.microservice.Order.Service.Service;

import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.ThreadLocalRandom;

@Service
public class LoadTestService {

    public long genrateCompute(int seconds){
        long startTime = System.nanoTime();
        long duration = seconds * seconds * 1_000_000_000L;

        long iterations = 0;
        byte[] data = "Order-Service-Load-Test".getBytes(StandardCharsets.UTF_8);

        try{

            MessageDigest digest = MessageDigest.getInstance("SHA-256");

            while (System.nanoTime() - startTime < duration) {

                data = digest.digest(data);
                iterations++;

            }

        } catch (NoSuchAlgorithmException e) {
            throw new IllegalArgumentException("SHA-256 algorithm unavailable"+e);
        }

        return iterations;
    }


    public long performCpuWork(int seconds) {

        long endTime = System.currentTimeMillis() + (seconds * 1000L);

        long iterations = 0;
        double result = 0;

        while (System.currentTimeMillis() < endTime) {

            double value = ThreadLocalRandom.current().nextDouble();

            result += Math.sqrt(value * 1000000);

            iterations++;
        }

        return iterations;
    }
}