package com.yousef.wedding.app.web.dto;

public class AdminStatsDto {

    // -------- totals --------
    public int totalGuests;

    // -------- token status --------
    public int tokenActive;
    public int tokenUsed;
    public int tokenRevoked;
    public int tokenExpired;

    // -------- RSVP status --------
    public int rsvpYes;
    public int rsvpNo;
    public int rsvpEmpty;

    // -------- attendance --------
    public int totalAttending;
}
