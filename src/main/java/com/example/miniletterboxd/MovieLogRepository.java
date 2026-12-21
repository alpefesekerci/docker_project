package com.example.miniletterboxd;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MovieLogRepository extends JpaRepository<MovieLog, Long> {
    List<MovieLog> findAllByOrderByIdDesc();
}
