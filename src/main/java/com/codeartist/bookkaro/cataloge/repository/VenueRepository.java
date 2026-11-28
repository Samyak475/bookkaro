package com.codeartist.bookkaro.cataloge.repository;

import com.codeartist.bookkaro.cataloge.domain.Venue;
import io.lettuce.core.dynamic.annotation.Param;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface VenueRepository extends JpaRepository<Venue,Long> {
    List<Venue> findByCityIgnoreCaseOptional(String city);

    @Query("""
    Select v from Venue v where :city is NULL or  UPPER(v.city)  = UPPER(:city)
""")
    List<Venue> findVenueByFilters(@Param("city") String city);
}
