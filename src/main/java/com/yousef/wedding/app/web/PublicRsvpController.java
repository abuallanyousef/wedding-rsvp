package com.yousef.wedding.app.web;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class PublicRsvpController {

    @GetMapping("/public/rsvp/{token}")
    public Map<String, Object> rsvp(@PathVariable String token) {
        return Map.of(
                "token", token,
                "status", "OK - public endpoint reachable"
        );
    }
}
