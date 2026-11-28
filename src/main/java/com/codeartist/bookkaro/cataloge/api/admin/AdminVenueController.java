package com.codeartist.bookkaro.cataloge.api.admin;

import com.codeartist.bookkaro.cataloge.api.dto.VenueDtos;
import com.codeartist.bookkaro.cataloge.domain.Venue;
import com.codeartist.bookkaro.cataloge.service.VenueService;
import jakarta.validation.Valid;
import org.jspecify.annotations.NonNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/admin/venue")
public class AdminVenueController {
    private final VenueService venueService;
    public AdminVenueController(VenueService venueService){this.venueService=venueService;}
    Logger log  = LoggerFactory.getLogger(AdminVenueController.class);
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED) // 201
    public VenueDtos.VenueResponse create(
            @Valid @RequestBody VenueDtos.VenueRequest venueRequest
    ){
        log.info("{} create",venueRequest);
        return VenueDtos.VenueResponse.from(venueService.create(venueRequest));
    }

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public VenueDtos.VenueResponse getById(@PathVariable Long id){
        log.info("Got Venue id {}",id);
        return VenueDtos.VenueResponse.from(venueService.getById(id));
    }

    @GetMapping()
    @ResponseStatus(HttpStatus.OK)
    public List<VenueDtos.VenueResponse> getVenues(
            @RequestParam(value = "city",required = false)String city ){
        log.info("Got Venue city {}",city);
        List<VenueDtos.VenueResponse> responses =new ArrayList<>();

         List<Venue> venueList = venueService.getVenues(city);
         for(Venue venue:venueList){
             responses .add(VenueDtos.VenueResponse.from(venue));
         }
         return responses;
    }

    //Delete Venues
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteVenueById(@PathVariable Long id){
        log.info("Got Delete request for Venue id {}",id);
        venueService.deleteById(id);
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.ACCEPTED)
    public VenueDtos.VenueResponse updateVenue(@PathVariable Long id,
                                               @Valid @RequestBody VenueDtos.VenueRequest venueRequest){
        log.info("Got update request for  Venue id {}",id);
       return VenueDtos.VenueResponse.from(venueService.update(id, venueRequest));
    }
}
