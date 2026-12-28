package com.urlshortener.URL_Shortener.service;

import com.urlshortener.URL_Shortener.entity.ShortUrl;
import com.urlshortener.URL_Shortener.Repository.ShortUrlRepository;
import com.urlshortener.URL_Shortener.util.ShortUrlGenerator;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class UrlShortenerService {

	private final ShortUrlRepository shortUrlRepository;
	private final ShortUrlGenerator shortUrlGenerator;

	public UrlShortenerService(
			ShortUrlRepository shortUrlRepository,
			ShortUrlGenerator shortUrlGenerator
	) {
		this.shortUrlRepository = shortUrlRepository;
		this.shortUrlGenerator = shortUrlGenerator;
	}

	@Transactional
	public ShortUrl createShortUrl(String originalUrl) {
		Optional<ShortUrl> existingUrl = shortUrlRepository.findByOriginalUrl(originalUrl);
		if (existingUrl.isPresent()) {
			return existingUrl.get();
		}

		String shortCode;
		do {
			shortCode = shortUrlGenerator.generateShortCode();
		} while (shortUrlRepository.findByShortUrl(shortCode).isPresent());

		ShortUrl shortUrl = new ShortUrl();
		shortUrl.setShortUrl(shortCode);
		shortUrl.setOriginalUrl(originalUrl);
		return shortUrlRepository.save(shortUrl);
	}

	@Transactional(readOnly = true)
	public Optional<String> getOriginalUrl(String shortCode) {
		return shortUrlRepository.findByShortUrl(shortCode)
				.map(ShortUrl::getOriginalUrl);
	}
}
