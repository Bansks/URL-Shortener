package com.urlshortener.URL_Shortener.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "short_urls")
@Getter
@Setter
public class ShortUrl {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(nullable = false, unique = true, length = 16, columnDefinition = "VARCHAR(16) CHARACTER SET ascii COLLATE ascii_bin")
	private String shortUrl;

	// Default VARCHAR(255) is too small for long URLs (e.g. query/token params); use 2048 to match ShortenUrlRequest
	@Column(nullable = false, length = 2048)
	private String originalUrl;

	@Column(nullable = false, updatable = false)
	private LocalDateTime createAt;

	private LocalDateTime expiresAt;

	@PrePersist
	void setCreateAtOnInsert() {
		if (createAt == null) {
			createAt = LocalDateTime.now();
		}
	}
}
