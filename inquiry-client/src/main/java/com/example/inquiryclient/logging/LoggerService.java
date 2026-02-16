package com.example.inquiryclient.logging;

import org.slf4j.MDC;
import org.springframework.stereotype.Service;

@Service
public class LoggerService {
    private final LogAdapter adapter;
    public LoggerService(DbLogAdapter adapter) {
        this.adapter = adapter;
    }

    public void log(String service, String request, String response, String status) {
        adapter.log(service, request, response, status, MDC.get("correlationId"));
    }
}


