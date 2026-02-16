package com.example.inquiryclient.logging;

import org.springframework.stereotype.Component;

@Component
public class RedisLogAdapter implements LogAdapter {
    @Override
    public void log(String serviceName,
                    String request,
                    String response,
                    String status,
                    String correlationId) {
        // save to redis
    }
}

