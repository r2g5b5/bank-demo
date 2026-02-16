package com.example.inquiryclient.logging;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Primary
@Component
public class DbLogAdapter implements LogAdapter {

    @Override
    public void log(String serviceName,
                    String request,
                    String response,
                    String status,
                    String correlationId) {
        // save to database
    }
}

