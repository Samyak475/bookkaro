package com.codeartist.bookkaro.cataloge.service;

import com.codeartist.bookkaro.cataloge.domain.Venue;
import com.codeartist.bookkaro.cataloge.api.dto.VenueDtos;
import com.codeartist.bookkaro.cataloge.repository.VenueRepository;
import org.apache.coyote.Response;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class VenueService {
private final VenueRepository venueRepository;

    public VenueService(VenueRepository venueRepository){
        this.venueRepository = venueRepository;
    }

    @Transactional()
    public Venue create(VenueDtos.VenueRequest venueRequest){
        return venueRepository.save(new Venue(venueRequest.name(),venueRequest.city(),venueRequest.address()));
    }

    // findById
    @Transactional(readOnly = true)
    public Venue getById(Long venueId){
      return  venueRepository.findById(venueId).orElseThrow(
              ()-> new ResponseStatusException(HttpStatus.NOT_FOUND, "Venue not found")
      );
    }

    // Get All Venues or By City if specfied in request
    @Transactional(readOnly = true)
    public List<Venue> getVenues(String city){
        return venueRepository.findVenueByFilters(city);
    }

    @Transactional()
    public void deleteById(Long venueId){
        venueRepository.delete(getById(venueId));
    }

    @Transactional  
    public Venue update(Long id , VenueDtos.VenueRequest venueRequest){
        Venue venue = this.getById(id);
        venue.updateVenue(venueRequest.name(), venueRequest.address(), venueRequest.city());
        return venue;
    }
}
