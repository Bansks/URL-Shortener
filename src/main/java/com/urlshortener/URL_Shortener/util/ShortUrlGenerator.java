package com.urlshortener.URL_Shortener.util;

import org.springframework.stereotype.Component;

import java.security.SecureRandom;

@Component
public class ShortUrlGenerator {

	private static final String BASE62_CHARACTERS =
			"0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";
	private static final int CODE_LENGTH = 7;

	private final SecureRandom secureRandom = new SecureRandom();

	public String generateShortCode() {
		StringBuilder code = new StringBuilder(CODE_LENGTH);
		for (int i = 0; i < CODE_LENGTH; i++) {
			code.append(BASE62_CHARACTERS.charAt(secureRandom.nextInt(BASE62_CHARACTERS.length())));
		}
		return code.toString();
	}
}
