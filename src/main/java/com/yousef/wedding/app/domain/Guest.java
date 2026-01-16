package com.yousef.wedding.app.domain;

import java.time.Instant;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;

@Entity
@Table(name = "guests")
public class Guest {

    @Id
    @Column(nullable = false, length = 64)
    private String token;

    @Column(nullable = false, length = 200)
    private String fullName;

    // Invitation + token lifecycle (PROD)
    @Column(nullable = false, length = 12)
    private String tokenStatus = "ACTIVE"; // ACTIVE / USED / REVOKED / EXPIRED

    // RSVP core
    @Column(length = 10)
    private String rsvpStatus; // YES / NO

    // total attending including primary (max 6) - will be auto-calculated in Phase 2
    private Integer guestsCount;

    @Column(length = 500)
    private String notes;

    // Extra fields you requested (stored in PROD)
    @Column(length = 200)
    private String email; // mandatory at RSVP time

    @Column(length = 40)
    private String phone; // with country code

    @Column(length = 60)
    private String country; // ISO country name stored as text (e.g., "Canada")

    @Column(length = 10)
    private String gender; // MALE / FEMALE

    @Column(length = 40)
    private String category; // Family/Relative/Brother/Friend/...

    // Audit
    private Instant createdAt;
    private Instant updatedAt;

    public Guest() { }

    public Guest(String token, String fullName) {
        this.token = token;
        this.fullName = fullName;
    }

    @PrePersist
    public void onCreate() {
        Instant now = Instant.now();
        this.createdAt = now;
        this.updatedAt = now;
        if (this.tokenStatus == null) this.tokenStatus = "ACTIVE";
    }

    @PreUpdate
    public void onUpdate() {
        this.updatedAt = Instant.now();
    }

    // ----- Getters / Setters -----

    public String getToken() { return token; }
    public void setToken(String token) { this.token = token; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getTokenStatus() { return tokenStatus; }
    public void setTokenStatus(String tokenStatus) { this.tokenStatus = tokenStatus; }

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

    public Instant getCreatedAt() { return createdAt; }
    public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }

    public Instant getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(Instant updatedAt) { this.updatedAt = updatedAt; }
}
