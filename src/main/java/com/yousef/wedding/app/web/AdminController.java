package com.yousef.wedding.app.web;

import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.yousef.wedding.app.service.GuestAdminService;
import com.yousef.wedding.app.web.dto.AdminGuestDto;
import com.yousef.wedding.app.web.dto.AdminGuestUpdateRequest;
import com.yousef.wedding.app.web.dto.AdminStatsDto;

@RestController
@RequestMapping("/admin")
public class AdminController {

    private final GuestAdminService adminService;

    public AdminController(GuestAdminService adminService) {
        this.adminService = adminService;
    }

    @GetMapping("/ping")
    public Map<String, Object> ping() {
        return Map.of("status", "OK", "message", "Admin endpoint is protected and working");
    }

    // ✅ NEW (Phase 3): Dashboard stats
    @GetMapping("/stats")
    public AdminStatsDto stats() {
        return adminService.getStats();
    }

    @GetMapping("/guests")
    public List<AdminGuestDto> listGuests(
            @RequestParam(required = false) String country,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String rsvpStatus,
            @RequestParam(required = false) String tokenStatus,
            @RequestParam(required = false) String q
    ) {
        return adminService.listGuests(country, category, rsvpStatus, tokenStatus, q);
    }

    @GetMapping("/guests/{token}")
    public AdminGuestDto getGuest(@PathVariable String token) {
        return adminService.getGuest(token);
    }

    @PutMapping("/guests/{token}")
    public AdminGuestDto updateGuest(@PathVariable String token,
                                     @RequestBody AdminGuestUpdateRequest req) {
        return adminService.updateGuest(token, req);
    }

    @PostMapping("/guests/{token}/status")
    public AdminGuestDto setStatus(@PathVariable String token,
                                   @RequestBody Map<String, String> body) {
        String status = body.get("tokenStatus");
        return adminService.setTokenStatus(token, status);
    }

    @GetMapping("/export/guests.csv")
    public ResponseEntity<byte[]> exportCsv() {
        String csv = adminService.exportGuestsCsv();
        byte[] bytes = csv.getBytes(StandardCharsets.UTF_8);

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=guests.csv")
                .contentType(MediaType.valueOf("text/csv"))
                .body(bytes);
    }
}
