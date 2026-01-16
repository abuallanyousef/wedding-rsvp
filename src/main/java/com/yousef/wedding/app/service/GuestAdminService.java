package com.yousef.wedding.app.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.yousef.wedding.app.domain.Guest;
import com.yousef.wedding.app.repo.GuestRepository;
import com.yousef.wedding.app.web.dto.AdminGuestDto;
import com.yousef.wedding.app.web.dto.AdminGuestUpdateRequest;
import com.yousef.wedding.app.web.dto.AdminStatsDto;

@Service
public class GuestAdminService {

    private final GuestRepository guestRepository;

    public GuestAdminService(GuestRepository guestRepository) {
        this.guestRepository = guestRepository;
    }

    // =========================================================
    // DASHBOARD STATS (FINAL – REAL COUNTS FROM DB)
    // =========================================================
    @Transactional(readOnly = true)
    public AdminStatsDto getStats() {

        List<Guest> guests = guestRepository.findAll();

        AdminStatsDto dto = new AdminStatsDto();
        dto.totalGuests = guests.size();

        for (Guest g : guests) {

            // ---------- Token status ----------
            String ts = g.getTokenStatus();
            if (ts != null) {
                if ("ACTIVE".equalsIgnoreCase(ts)) dto.tokenActive++;
                else if ("USED".equalsIgnoreCase(ts)) dto.tokenUsed++;
                else if ("REVOKED".equalsIgnoreCase(ts)) dto.tokenRevoked++;
                else if ("EXPIRED".equalsIgnoreCase(ts)) dto.tokenExpired++;
            }

            // ---------- RSVP status ----------
            String rsvp = g.getRsvpStatus();
            if (rsvp == null || rsvp.trim().isEmpty()) {
                dto.rsvpEmpty++;
            } else if ("YES".equalsIgnoreCase(rsvp)) {
                dto.rsvpYes++;
                dto.totalAttending++;   // simple rule: YES = attending
            } else if ("NO".equalsIgnoreCase(rsvp)) {
                dto.rsvpNo++;
            }
        }

        return dto;
    }

    // =========================================================
    // LIST GUESTS (keep your own implementation if you had one)
    // =========================================================
    @Transactional(readOnly = true)
    public List<AdminGuestDto> listGuests(
            String country,
            String category,
            String rsvpStatus,
            String tokenStatus,
            String q
    ) {
        throw new UnsupportedOperationException("Use your existing listGuests implementation.");
    }

    // =========================================================
    // GET SINGLE GUEST
    // =========================================================
    @Transactional(readOnly = true)
    public AdminGuestDto getGuest(String token) {
        Guest g = getGuestOrThrow(token);
        return toAdminGuestDto(g);
    }

    // =========================================================
    // UPDATE GUEST
    // =========================================================
    @Transactional
    public AdminGuestDto updateGuest(String token, AdminGuestUpdateRequest req) {
        Guest g = getGuestOrThrow(token);

        if (req != null) {
            // AdminGuestUpdateRequest uses PUBLIC FIELDS
            if (req.fullName != null) g.setFullName(clean(req.fullName));
            if (req.category != null) g.setCategory(clean(req.category));
            if (req.notes != null) g.setNotes(clean(req.notes));
        }

        guestRepository.save(g);
        return toAdminGuestDto(g);
    }

    // =========================================================
    // SET TOKEN STATUS
    // =========================================================
    @Transactional
    public AdminGuestDto setTokenStatus(String token, String tokenStatus) {
        Guest g = getGuestOrThrow(token);
        g.setTokenStatus(clean(tokenStatus));
        guestRepository.save(g);
        return toAdminGuestDto(g);
    }

    // =========================================================
    // EXPORT CSV
    // =========================================================
    @Transactional(readOnly = true)
    public String exportGuestsCsv() {
        List<Guest> guests = guestRepository.findAll();

        StringBuilder sb = new StringBuilder();
        sb.append("token,fullName,category,rsvpStatus,tokenStatus,notes\n");

        for (Guest g : guests) {
            sb.append(csv(g.getToken())).append(',')
              .append(csv(g.getFullName())).append(',')
              .append(csv(g.getCategory())).append(',')
              .append(csv(g.getRsvpStatus())).append(',')
              .append(csv(g.getTokenStatus())).append(',')
              .append(csv(g.getNotes()))
              .append('\n');
        }

        return sb.toString();
    }

    // =========================================================
    // HELPERS
    // =========================================================
    private Guest getGuestOrThrow(String token) {
        String t = clean(token);
        if (isBlank(t)) throw new IllegalArgumentException("token is required");

        return guestRepository.findById(t)
                .orElseThrow(() -> new IllegalStateException("token not found"));
    }

    private String clean(String v) {
        return v == null ? null : v.trim();
    }

    private boolean isBlank(String v) {
        return v == null || v.trim().isEmpty();
    }

    private String csv(String v) {
        if (v == null) return "";
        String s = v.replace("\"", "\"\"");
        if (s.contains(",") || s.contains("\n") || s.contains("\"") || s.contains("\r")) {
            return "\"" + s + "\"";
        }
        return s;
    }

    private AdminGuestDto toAdminGuestDto(Guest g) {
        AdminGuestDto dto = new AdminGuestDto();
        dto.token = g.getToken();
        dto.fullName = g.getFullName();
        dto.category = g.getCategory();
        dto.notes = g.getNotes();
        dto.rsvpStatus = g.getRsvpStatus();
        dto.tokenStatus = g.getTokenStatus();
        return dto;
    }
}
