package com.codeartist.bookkaro.cataloge.service;

import com.codeartist.bookkaro.cataloge.api.dto.ScreenDtos;
import com.codeartist.bookkaro.cataloge.domain.Screen;
import com.codeartist.bookkaro.cataloge.domain.Venue;
import com.codeartist.bookkaro.cataloge.repository.ScreenRepository;
import com.codeartist.bookkaro.cataloge.repository.VenueRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class ScreenService {

    private  final VenueService venueService;
    private  final ScreenRepository screenRepository;
    private final  SeatService seatService;
    private final Logger logger = LoggerFactory.getLogger(ScreenService.class);

    public ScreenService(VenueService venueService, ScreenRepository screenRepository, SeatService seatService) {
        this.venueService = venueService;
        this.screenRepository = screenRepository;
        this.seatService = seatService;
    }

    //Create Screen vi VenueId and Details
    @Transactional
    public Screen create(Long venueId, ScreenDtos.ScreenRequest request ) {
        logger.info("Create Screen Request"+ venueId + "ScreenRequest" + request);
        // Get Venue Details By Id
        Venue venue = venueService.getById(venueId);


        // check if any screen already exist with same Name and VenueId.
        if(screenRepository.existsByNameAndVenueId(request.name(),venueId)){
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Screen with same name and venue Id exist");
        }

        // save Screen
      Screen screen =  screenRepository.save(new Screen(request.name(), request.rowCount(), request.seatsPerRow(),venue));
        // Save seats
        seatService.createSeat(screen, request.rowCount(), request.seatsPerRow());
        logger.info("Screen Created for Screen {} Venue {}",screen.getName(),venueId);
        // return screen details
        return screen;
    }
    //getScreenById
    public List<Screen> getScreens(Long venueId){
        logger.info("Getting All screens for VenueId {}"+venueId);
        return screenRepository.findByVenueId(venueId);
    }
    // deleteScreen


}
