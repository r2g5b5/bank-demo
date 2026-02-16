package com.example.inquiryclient.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@Component
@ConfigurationProperties(prefix = "services")
public class ServiceUrls {
    private Map<String, String> urls = new HashMap<>();
    public Map<String, String> getUrls() { return urls; }
    public void setUrls(Map<String, String> urls) { this.urls = urls; }
    public String getUrl(String serviceName) {
        return urls.get(serviceName);
    }
}
