package com.example.inquiryclient.client;

import com.example.inquiryclient.config.ServiceUrls;
import com.example.inquiryclient.core.BaseClient;
import com.example.inquiryclient.core.ClientExecutor;
import org.springframework.stereotype.Service;


@Service
public class SabteAhvalClient extends BaseClient<String, String> {

    public SabteAhvalClient(ClientExecutor executor, ServiceUrls serviceUrls) {
        super(executor, serviceUrls, "sabteAhval");
    }
    @Override
    protected String buildUri(String baseUrl, String requestDto) {
        return baseUrl + "/test/" + requestDto;
    }
    @Override
    protected Class<String> getResponseType() {
        return String.class;
    }
}


