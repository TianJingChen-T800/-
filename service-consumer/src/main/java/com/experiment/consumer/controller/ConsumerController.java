package com.experiment.consumer.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
public class ConsumerController {

    private final RestTemplate restTemplate;

    public ConsumerController(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @GetMapping("/call/{name}")
    public String callProvider(@PathVariable String name) {
        String url = "http://service-provider/hello/" + name;
        return restTemplate.getForObject(url, String.class);
    }

    @GetMapping("/call/info")
    public String callInfo() {
        String url = "http://service-provider/info";
        return restTemplate.getForObject(url, String.class);
    }
}
