package com.yousef.wedding.app.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.stereotype.Service;

import com.yousef.wedding.app.domain.Guest;

@Service
public class InMemoryGuestStore {

    private final Map<String, Guest> byToken = new ConcurrentHashMap<>();

    public InMemoryGuestStore() {
        // Seed one test guest token for local testing (optional)
        byToken.put("TOKEN123", new Guest("TOKEN123", "Test Guest"));
    }

    public Guest findByToken(String token) {
        if (token == null) return null;
        return byToken.get(token);
    }

    public Guest save(Guest guest) {
        if (guest == null || guest.getToken() == null) return null;
        byToken.put(guest.getToken(), guest);
        return guest;
    }

    public List<Guest> findAll() {
        return new ArrayList<>(byToken.values());
    }

    public void deleteByToken(String token) {
        if (token == null) return;
        byToken.remove(token);
    }
}
