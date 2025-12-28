package com.urlShortener.linklytics.controller;

import com.urlShortener.linklytics.models.UrlMapping;
import com.urlShortener.linklytics.service.UrlMappingService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.security.PrivateKey;

@RestController
@AllArgsConstructor
public class RedirectController {

    private UrlMappingService urlMappingService;

    @GetMapping("/{shortUrl}")
    public ResponseEntity<Void> redirect(@PathVariable String shortUrl){
        UrlMapping urlMapping = urlMappingService.getOriginalUrl(shortUrl);

        if (urlMapping != null) {
            String original = urlMapping.getOriginalUrl();

            // Auto-fix missing scheme
            if (!original.startsWith("http://") && !original.startsWith("https://")) {
                original = "https://" + original;
            }

            HttpHeaders headers = new HttpHeaders();
            headers.add("Location", original);

            return ResponseEntity.status(302).headers(headers).build();
        }

        return ResponseEntity.notFound().build();

    }
}
