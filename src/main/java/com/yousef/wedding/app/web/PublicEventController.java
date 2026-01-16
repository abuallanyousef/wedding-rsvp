package com.yousef.wedding.app.web;

import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/public")
public class PublicEventController {

    @GetMapping("/event")
    public Map<String, Object> event() {
        return Map.of(
            "eventName", "Wedding RSVP",
            "status", "OK"
        );
    }

    @GetMapping("/ping")
    public String ping() {
        return "OK";
    }
}
