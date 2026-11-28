package com.codeartist.bookkaro.cataloge.api.dto;

import com.codeartist.bookkaro.cataloge.domain.Venue;
import jakarta.validation.constraints.NotBlank;

public class VenueDtos{
    public record VenueRequest(
           @NotBlank(message = "name is requried") String name,
            @NotBlank(message = "city is requried") String city,
            String address
    ){

    }

    public record VenueResponse(Long id , String name , String city , String address){
        public static  VenueResponse from (Venue v){
            return new VenueResponse(v.getId(), v.getName(), v.getCity(), v.getAddress());
        }
    }
}
