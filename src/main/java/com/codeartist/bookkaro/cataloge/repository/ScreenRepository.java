package com.codeartist.bookkaro.cataloge.repository;

import com.codeartist.bookkaro.cataloge.domain.Screen;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ScreenRepository extends JpaRepository<Screen, Long> {
   public Boolean existsByNameAndVenueId(String name, Long venueId);
  public   List<Screen> findByVenueId(Long venueId);
}
