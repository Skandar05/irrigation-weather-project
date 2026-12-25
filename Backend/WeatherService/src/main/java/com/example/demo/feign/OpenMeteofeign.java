
package com.example.demo.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.Dto.OpenMeteoResponseDto;

@FeignClient(
    name = "open-meteo",
    url = "https://api.open-meteo.com/v1"
)
public interface OpenMeteofeign {

    @GetMapping("/forecast")
    OpenMeteoResponseDto getPrevisions(

        @RequestParam("latitude")
        Double latitude,

        @RequestParam("longitude")
        Double longitude,

        @RequestParam("daily")
        String daily,

        @RequestParam("timezone")
        String timezone
    );
}
