package com.yousef.wedding.app.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.yousef.wedding.app.domain.Guest;
import com.yousef.wedding.app.domain.GuestCompanion;
import com.yousef.wedding.app.repo.GuestCompanionRepository;
import com.yousef.wedding.app.repo.GuestRepository;
import com.yousef.wedding.app.web.dto.CompanionDto;
import com.yousef.wedding.app.web.dto.PublicRsvpRequest;

@Service
public class PublicRsvpService {

    private final GuestRepository guestRepository;
    private final GuestCompanionRepository companionRepository;

    public PublicRsvpService(GuestRepository guestRepository,
                             GuestCompanionRepository companionRepository) {
        this.guestRepository = guestRepository;
        this.companionRepository = companionRepository;
    }

    /**
     * Used by PublicRsvpController GET /public/validate?token=...
     */
    @Transactional(readOnly = true)
    public Guest validateToken(String token) {
        return validateTokenOrThrow(token);
    }

    /**
     * Used by PublicRsvpController POST /public/rsvp
     * Body = PublicRsvpRequest
     */
    @Transactional
    public Guest submitRsvp(PublicRsvpRequest req) {
        if (req == null) throw new IllegalArgumentException("request is required");

        String token = clean(req.getToken());
        String status = clean(req.getRsvpStatus());

        List<CompanionDto> companions = req.getCompanions();

        Guest guest = validateTokenOrThrow(token);

        // Update RSVP status + mark token used
        guest.setRsvpStatus(status);
        guest.setTokenStatus("USED");
        guestRepository.save(guest);

        // Replace companions list
        companionRepository.deleteByToken(guest.getToken());

        // Save companions only if attending
        if ("YES".equalsIgnoreCase(status) && companions != null) {
            for (CompanionDto c : companions) {
                if (c == null) continue;

                GuestCompanion gc = new GuestCompanion();
                gc.setToken(guest.getToken());

                // CompanionDto uses getters (as you fixed earlier)
                gc.setRelation(clean(c.getRelation()));
                gc.setName(clean(c.getName()));
                gc.setAge(c.getAge());
                gc.setGender(clean(c.getGender()));

                companionRepository.save(gc);
            }
        }

        return guest;
    }

    // ---------------- helpers ----------------

    private Guest validateTokenOrThrow(String token) {
        String t = clean(token);
        if (isBlank(t)) {
            throw new IllegalArgumentException("token is required");
        }
        return guestRepository.findById(t)
                .orElseThrow(() -> new IllegalStateException("token not found"));
    }

    private String clean(String v) {
        return v == null ? null : v.trim();
    }

    private boolean isBlank(String v) {
        return v == null || v.trim().isEmpty();
    }
}
