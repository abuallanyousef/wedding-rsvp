package com.yousef.wedding.app.web.dto;

import java.time.Instant;
import java.util.List;

public class AdminGuestDto {

    public String token;
    public String fullName;

    public String tokenStatus;   // ACTIVE/USED/REVOKED/EXPIRED
    public String rsvpStatus;    // YES/NO
    public Integer guestsCount;

    public String email;
    public String phone;
    public String country;
    public String gender;
    public String category;
    public String notes;

    public Instant createdAt;
    public Instant updatedAt;

    // ✅ companions list returned to admin
    public List<CompanionDto> companions;
}
