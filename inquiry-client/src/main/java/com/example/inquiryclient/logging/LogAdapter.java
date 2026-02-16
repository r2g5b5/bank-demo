package com.example.inquiryclient.logging;

public interface LogAdapter {
    void log(String serviceName, String request, String response, String status, String correlationId);
}