package com.example.inquiryclient.core;

import com.example.inquiryclient.config.ServiceUrls;
import org.springframework.http.HttpMethod;

import java.util.concurrent.CompletableFuture;

public abstract class BaseClient<IN, OUT> {
    protected final ClientExecutor executor;
    protected final String serviceName;
    protected final ServiceUrls serviceUrls;

    protected BaseClient(ClientExecutor executor, ServiceUrls serviceUrls, String serviceName) {
        this.executor = executor;
        this.serviceUrls = serviceUrls;
        this.serviceName = serviceName;
    }

    public CompletableFuture<OUT> execute(HttpMethod method, IN requestDto) {
        String baseUrl = serviceUrls.getUrl(serviceName);
        if (baseUrl == null) {
            throw new IllegalStateException("Base URL not configured for service: " + serviceName);
        }
        String fullUri = buildUri(baseUrl, requestDto);
        Object body = method == HttpMethod.GET ? null : requestDto;
        return executor.execute(serviceName, fullUri, method, body, getResponseType());
    }


    protected abstract String buildUri(String baseUrl, IN requestDto);
    protected abstract Class<OUT> getResponseType();
}


