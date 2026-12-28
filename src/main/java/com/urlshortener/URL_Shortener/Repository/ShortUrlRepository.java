package com.urlshortener.URL_Shortener.Repository;

import com.urlshortener.URL_Shortener.entity.ShortUrl;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface ShortUrlRepository extends JpaRepository<ShortUrl, Long> {

	@Query("select s from ShortUrl s where s.shortUrl = :shortCode")
	Optional<ShortUrl> findByShortUrl(@Param("shortCode") String shortCode);

	Optional<ShortUrl> findByOriginalUrl(String originalUrl);
}
