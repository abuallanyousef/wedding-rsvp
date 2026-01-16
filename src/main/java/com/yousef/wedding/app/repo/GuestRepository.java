package com.yousef.wedding.app.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.yousef.wedding.app.domain.Guest;

public interface GuestRepository extends JpaRepository<Guest, String> {

    Optional<Guest> findByToken(String token);

    void deleteByToken(String token);
}
