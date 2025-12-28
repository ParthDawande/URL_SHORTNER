package com.urlShortener.linklytics.Repository;

import com.urlShortener.linklytics.models.UrlMapping;
import com.urlShortener.linklytics.models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UrlMappingRepository extends JpaRepository<UrlMapping,Long> {
    UrlMapping findByShortUrl(String shortUrl);
    List<UrlMapping> findByUser(User user);

    @Query(value = "select * from url_mapping where user_id=:userId",nativeQuery = true)
    List<UrlMapping> findAllByUser(Long userId);
}
