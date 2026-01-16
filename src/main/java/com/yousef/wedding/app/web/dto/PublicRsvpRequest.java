package com.yousef.wedding.app.web.dto;

import java.util.ArrayList;
import java.util.List;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class PublicRsvpRequest {

    @NotBlank(message = "token is required")
    private String token;

    @NotBlank(message = "rsvpStatus is required")
    @Pattern(regexp = "YES|NO", message = "rsvpStatus must be YES or NO")
    private String rsvpStatus;

    // We will compute guestsCount from companions in service for accuracy.
    // Keeping it optional for compatibility; service will override if needed.
    private Integer guestsCount;

    private String notes;

    // Permanent identity fields
    @NotBlank(message = "email is required")
    @Email(message = "email must be valid")
    private String email;

    private String phone;

    // ISO country name (we’ll submit as a string like "Canada")
    @NotBlank(message = "country is required")
    private String country;

    // MALE/FEMALE
    @Pattern(regexp = "MALE|FEMALE", message = "gender must be MALE or FEMALE")
    private String gender;

    // Category from your dropdown
    @NotBlank(message = "category is required")
    private String category;

    // 0..5 companions (since main guest is +1 => total max 6)
    @Valid
    @Size(max = 5, message = "companions max is 5")
    private List<CompanionDto> companions = new ArrayList<>();

    public String getToken() { return token; }
    public void setToken(String token) { this.token = token; }

    public String getRsvpStatus() { return rsvpStatus; }
    public void setRsvpStatus(String rsvpStatus) { this.rsvpStatus = rsvpStatus; }

    public Integer getGuestsCount() { return guestsCount; }
    public void setGuestsCount(Integer guestsCount) { this.guestsCount = guestsCount; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }

    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public List<CompanionDto> getCompanions() { return companions; }
    public void setCompanions(List<CompanionDto> companions) {
        this.companions = (companions == null) ? new ArrayList<>() : companions;
    }
}
