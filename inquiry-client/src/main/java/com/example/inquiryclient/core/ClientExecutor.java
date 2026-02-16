package com.example.inquiryclient.core;

import com.example.inquiryclient.logging.LoggerService;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.time.Duration;
import java.util.concurrent.CompletableFuture;

@Service
public class ClientExecutor {

    private final WebClient webClient;
    private final LoggerService loggerService;

    public ClientExecutor(WebClient webClient, LoggerService loggerService) {
        this.webClient = webClient;
        this.loggerService = loggerService;
    }

    public <IN, OUT> CompletableFuture<OUT> execute(
            String serviceName,
            String uri,
            HttpMethod method,
            IN requestBody,
            Class<OUT> responseType
    ) {
        String requestString = requestBody == null ? "" : requestBody.toString();

        return webClient
                .method(method)
                .uri(uri)
                .bodyValue(requestBody == null ? "" : requestBody)
                .retrieve()
                .bodyToMono(responseType)
                .timeout(Duration.ofSeconds(5))
                .doOnSuccess(response ->
                        loggerService.log(serviceName, requestString, response.toString(), "SUCCESS"))
                .doOnError(error ->
                        loggerService.log(serviceName, requestString, error.getMessage(), "FAILED"))
                .toFuture();
    }
}

