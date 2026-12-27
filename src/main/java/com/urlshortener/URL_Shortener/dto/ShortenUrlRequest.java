
package com.urlshortener.URL_Shortener.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.validator.constraints.URL;

@Getter
@Setter
public class ShortenUrlRequest {

	@NotBlank
	// Match ShortUrl.originalUrl column length so oversized URLs fail validation instead of DB insert
	@Size(max = 2048, message = "URL must not exceed 2048 characters")
	// Bare @URL also allows schemes like file:// or ftp://; this method checks http/https and no spaces in Java
	@URL
	private String url;

	public boolean hasHttpSchemeWithoutWhitespace() {
		if (url == null || url.isBlank()) {
			return false;
		}

		for (int i = 0; i < url.length(); i++) {
			if (Character.isWhitespace(url.charAt(i))) {
				return false;
			}
		}

		String lower = url.toLowerCase();
		return lower.startsWith("http://") || lower.startsWith("https://");
	}
	/*
	Alternative approach to handle the url with regex and @Pattern an in built utility from spring
	@NotBlank
	// Match ShortUrl.originalUrl column length so oversized URLs fail validation instead of DB insert
	@Size(max = 2048, message = "URL must not exceed 2048 characters")
	// Restrict schemes to http/https (bare @URL also allows file://, ftp://, etc.) and reject whitespace
	@Pattern(regexp = "^(?i)https?://\\S+$", message = "URL must start with http:// or https://")
	@URL
	private String url;*/
}