package com.example.requestservice;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpMethod;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.inquiryclient.client.SabteAhvalClient;

@RestController
public class TestController {

    private final SabteAhvalClient client;
    private static final Logger log = LoggerFactory.getLogger(TestController.class);

    public TestController(SabteAhvalClient client) {
        this.client = client;
    }

    @GetMapping("/check/{code}")
    public String check(@PathVariable String code) throws Exception {
        log.info("Verify request received {}", code);
        return client.execute(HttpMethod.GET,code).get();
    }
}
