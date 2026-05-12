package com.narensoft.in.localnetworkdemo.controllers;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.InetAddress;
import java.time.Instant;
import java.util.Map;

@RestController
public class PingController {

    @GetMapping("/ping")
    public Map<String, Object> ping() throws Exception {
        return Map.of(
                "status", "ok",
                "host", InetAddress.getLocalHost().getHostName(),
                "timestamp", Instant.now().toString()
        );
    }
}