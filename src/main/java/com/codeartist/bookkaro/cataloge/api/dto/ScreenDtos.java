package com.codeartist.bookkaro.cataloge.api.dto;

import com.codeartist.bookkaro.cataloge.domain.Screen;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import org.jspecify.annotations.NonNull;

public class ScreenDtos {
    public record ScreenRequest(
           @NotBlank(message ="name is requried") String name ,
//           @NotBlank(message = "Number of rows are requried")
           @Min(value = 1,message = "Minimum 1 row is requried in screen")
           @Max(value = 26 ,  message = "Maximum 26 row are allowed") int rowCount,

//           @NotBlank(message = "seats in row are required")
           @Min(value = 1,message = "Minimum  1 seat is requried per row in screen")
           @Max(value = 30 ,  message = "Maximum 30 seats are allowed per row")int seatsPerRow)
    {

    }

    public record ScreenResponse(Long id , String name,Long venueId , int rowCount,int seatsPerRow,int totalSeats) {
        public static ScreenResponse from(Screen s){
            return new ScreenResponse(
                    s.getId(),
                    s.getName(),
                    s.getVenue().getId(),
                    s.getRowCount(),
                    s.getSeatsPerRow(),
                    s.getSeatsPerRow()* s.getRowCount()
            );
        }
    }
}
