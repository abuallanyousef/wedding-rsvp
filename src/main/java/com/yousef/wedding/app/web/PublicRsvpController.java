package com.yousef.wedding.app.web;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.yousef.wedding.app.domain.Guest;
import com.yousef.wedding.app.service.PublicRsvpService;
import com.yousef.wedding.app.web.dto.PublicRsvpRequest;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/public")
public class PublicRsvpController {

    private final PublicRsvpService publicService;

    public PublicRsvpController(PublicRsvpService publicService) {
        this.publicService = publicService;
    }

    /**
     * Token validation endpoint used by rsvp.html on page load.
     * Example: GET /public/validate?token=TOKEN123
     */
    @GetMapping("/validate")
    public ResponseEntity<?> validate(@RequestParam String token) {
        Guest g = publicService.validateToken(token);

        return ResponseEntity.ok(
                Map.of(
                        "ok", true,
                        "token", g.getToken(),
                        "fullName", g.getFullName(),
                        "tokenStatus", g.getTokenStatus()
                )
        );
    }

    /**
     * RSVP submit endpoint.
     * Example: POST /public/rsvp  (JSON body = PublicRsvpRequest)
     */
    @PostMapping("/rsvp")
    public ResponseEntity<?> submit(@Valid @RequestBody PublicRsvpRequest req) {
        Guest g = publicService.submitRsvp(req);

        return ResponseEntity.ok(
                Map.of(
                        "ok", true,
                        "status", "OK",
                        "token", g.getToken(),
                        "fullName", g.getFullName(),
                        "tokenStatus", g.getTokenStatus(),
                        "rsvpStatus", g.getRsvpStatus(),
                        "guestsCount", g.getGuestsCount(),
                        "notes", g.getNotes() == null ? "" : g.getNotes()
                )
        );
    }
}
