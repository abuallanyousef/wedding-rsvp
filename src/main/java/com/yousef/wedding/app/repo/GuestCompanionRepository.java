package com.yousef.wedding.app.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.yousef.wedding.app.domain.GuestCompanion;

public interface GuestCompanionRepository extends JpaRepository<GuestCompanion, Long> {

    List<GuestCompanion> findByToken(String token);

    List<GuestCompanion> findByTokenIn(List<String> tokens);

    void deleteByToken(String token);
}
