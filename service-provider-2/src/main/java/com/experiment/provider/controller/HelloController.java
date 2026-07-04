package com.experiment.provider.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/hello/{name}")
    public String hello(@PathVariable String name) {
        return "Hello, " + name + "! 来自服务提供者2 (端口: 8082)";
    }

    @GetMapping("/info")
    public String info() {
        return "服务提供者2 - 运行在端口8082";
    }
}
