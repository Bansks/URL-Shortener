package com.urlshortener.URL_Shortener.controller;

import com.urlshortener.URL_Shortener.entity.ShortUrl;
import com.urlshortener.URL_Shortener.dto.ShortenUrlRequest;
import com.urlshortener.URL_Shortener.service.UrlShortenerService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;

@Controller
public class HomeController {

	private final UrlShortenerService urlShortenerService;

	public HomeController(UrlShortenerService urlShortenerService) {

		this.urlShortenerService = urlShortenerService;
	}

	@GetMapping("/")
	public String home(Model model) {
		model.addAttribute("shortenUrlRequest", new ShortenUrlRequest());
		return "index";
	}

	@PostMapping("/shorten")
	public String shorten(
			@Valid @ModelAttribute("shortenUrlRequest") ShortenUrlRequest request,
			BindingResult bindingResult,
			Model model
	) {
		if (bindingResult.hasErrors()) {
			return "index";
		}

		ShortUrl shortUrl = urlShortenerService.createShortUrl(request.getUrl());
		String generatedUrl = ServletUriComponentsBuilder.fromCurrentContextPath()
				.path("/{shortCode}")
				.buildAndExpand(shortUrl.getShortUrl())
				.toUriString();
		model.addAttribute("shortUrl", generatedUrl);
		return "index";
	}

	@RequestMapping(path = "/{shortCode}", method = {RequestMethod.GET, RequestMethod.POST})
	public ResponseEntity<Void> redirectToOriginalUrl(@PathVariable String shortCode) {
		String originalUrl = urlShortenerService.getOriginalUrl(shortCode)
				.orElseThrow(() -> new ResponseStatusException(
						HttpStatus.NOT_FOUND, "Short URL not found"));

		// Validate stored URL and set Location directly instead of "redirect:" to block non-HTTP(S)
		// schemes and avoid Spring RedirectView expanding {template} placeholders in the target URL
		URI targetUri;
		try {
			targetUri = URI.create(originalUrl);
		} catch (IllegalArgumentException ex) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid destination URL");
		}

		String scheme = targetUri.getScheme();
		if (scheme == null
				|| (!scheme.equalsIgnoreCase("http") && !scheme.equalsIgnoreCase("https"))
				|| targetUri.getHost() == null) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Unsupported destination URL");
		}

		return ResponseEntity.status(HttpStatus.FOUND)
				.location(targetUri)
				.build();
	}
}
