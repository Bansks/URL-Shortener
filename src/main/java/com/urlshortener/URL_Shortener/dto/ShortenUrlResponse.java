package com.urlshortener.URL_Shortener.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class ShortenUrlResponse {

	private String shortCode;
	private String shortUrl;
	private String originalUrl;
	private LocalDateTime createdAt;
	private LocalDateTime expiresAt;
}
