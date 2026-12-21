package com.example.miniletterboxd;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Entity
@Table(name = "movie_logs")
public class MovieLog {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Film adını girin.")
    @Size(max = 255, message = "Film adı en fazla 255 karakter olabilir.")
    @Column(nullable = false)
    private String title;

    private Integer releaseYear;

    @NotNull(message = "Bir puan seçin.")
    @Min(value = 1, message = "Puan en az 1 olmalı.")
    @Max(value = 5, message = "Puan en fazla 5 olmalı.")
    @Column(nullable = false)
    private Integer rating;

    @Size(max = 500, message = "Yorum en fazla 500 karakter olabilir.")
    @Column(length = 500)
    private String review;

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate watchedDate;

    public Long getId() { return id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title == null ? null : title.strip(); }

    public Integer getReleaseYear() { return releaseYear; }
    public void setReleaseYear(Integer releaseYear) { this.releaseYear = releaseYear; }

    public Integer getRating() { return rating; }
    public void setRating(Integer rating) { this.rating = rating; }

    public String getReview() { return review; }
    public void setReview(String review) { this.review = review; }

    public LocalDate getWatchedDate() { return watchedDate; }
    public void setWatchedDate(LocalDate watchedDate) { this.watchedDate = watchedDate; }
}
