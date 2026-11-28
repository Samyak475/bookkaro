package com.codeartist.bookkaro.cataloge.service;

import com.codeartist.bookkaro.cataloge.domain.Screen;
import com.codeartist.bookkaro.cataloge.domain.Seat;
import com.codeartist.bookkaro.cataloge.repository.SeatRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class SeatService {
    private final SeatRepository seatRepository;
    private final Logger logger  = LoggerFactory.getLogger(SeatService.class);
    public SeatService(SeatRepository seatRepository) {this.seatRepository = seatRepository;}

    // create Seat Record for Given Screen Id
    @Transactional(propagation = Propagation.REQUIRED)
    public void createSeat(Screen screen, int rowLabel , int seatNumber){
        List<Seat> seatList = new ArrayList<>();

        for(int row =0 ;row<rowLabel ;row++){
            String label = String.valueOf((char)('A'+row));
            logger.debug("Create seat Request" + label);
            for(int number = 1 ;number<=seatNumber;number++){

                seatList.add(new Seat(screen,label,number));
            }
        }
        seatRepository.saveAll(seatList); // one Batch  ,not N insert in Loop in case of Primary key is sequence
        // in case of identity since it has to be handled by db it need to insert one by one only
        logger.info("{} Seat Created for Screen {}",seatList.size(),screen.getName());
    }


}
