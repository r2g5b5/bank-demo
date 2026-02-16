package com.example.inquiryclient.logging;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class FileLogAdapter implements LogAdapter {

    private static final Logger log = LoggerFactory.getLogger(FileLogAdapter.class);

    @Override
    public void log(String serviceName, String request, String response, String status, String correlationId) {
        log.info("""
                Service={}
                correlationId={}
                request={}
                response={}
                status={}
                """,
                serviceName,
                correlationId,
                request,
                response,
                status);
    }
}

