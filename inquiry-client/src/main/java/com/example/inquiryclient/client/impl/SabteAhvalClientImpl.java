package com.example.inquiryclient.client.impl;
import com.example.inquiryclient.client.SabteAhvalClient;
import org.slf4j.*;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.retry.annotation.Retryable;
import org.springframework.retry.annotation.EnableRetry;

import java.time.Duration;
import java.util.concurrent.CompletableFuture;

@EnableRetry
@Service
public class SabteAhvalClientImpl implements SabteAhvalClient {

    private static final Logger log =
            LoggerFactory.getLogger(SabteAhvalClientImpl.class);

    private final WebClient webClient;

    public SabteAhvalClientImpl(WebClient webClient) {

        this.webClient = webClient;

    }

    @Retryable(maxAttempts = 3)
    @Override
    public CompletableFuture<String> inquiry(String nationalCode) {

        log.info("Start inquiry nationalCode={}", nationalCode);

        return webClient.get()

                .uri("/test/" + nationalCode)

                .retrieve()

                .bodyToMono(String.class)

                .timeout(Duration.ofSeconds(5))

                .doOnError(e ->
                        log.error("Error calling external", e))

                .toFuture();

    }

}

