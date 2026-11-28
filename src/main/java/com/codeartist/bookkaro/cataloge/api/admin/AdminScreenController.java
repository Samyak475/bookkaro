package com.codeartist.bookkaro.cataloge.api.admin;

import com.codeartist.bookkaro.cataloge.api.dto.ScreenDtos;
import com.codeartist.bookkaro.cataloge.domain.Screen;
import com.codeartist.bookkaro.cataloge.service.ScreenService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("admin/venues/{venueId}/screens")
public class AdminScreenController {
    private final ScreenService screenService;
    private Logger logger = LoggerFactory.getLogger(AdminScreenController.class);
    public AdminScreenController(ScreenService screenService) {
        this.screenService = screenService;
    }

    @PostMapping()
    @ResponseStatus(HttpStatus.CREATED)
    public ScreenDtos.ScreenResponse create (
            @PathVariable Long venueId,
            @Valid @RequestBody ScreenDtos.ScreenRequest screenRequest
    ){
        logger.info("Create Screen Request");
        return ScreenDtos.ScreenResponse.from(screenService.create(venueId,screenRequest));
    }


    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<ScreenDtos.ScreenResponse> screensByVenueId(
            @PathVariable Long venueId
    ){
        logger.info("Get All Screen By Venue Id {}",venueId);
      List<ScreenDtos.ScreenResponse> responses  = new ArrayList<ScreenDtos.ScreenResponse>();

       List<Screen> screens = screenService.getScreens(venueId);
       for(Screen screen : screens){
           responses.add(ScreenDtos.ScreenResponse.from(screen));
       }
       return responses;
    }
}
