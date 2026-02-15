package com.example.inquiryclient.client;

import java.util.concurrent.CompletableFuture;

public interface SabteAhvalClient {

    CompletableFuture<String> inquiry(String nationalCode);

}