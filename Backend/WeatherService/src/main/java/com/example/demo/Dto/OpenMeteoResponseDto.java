
package com.example.demo.Dto;

import java.util.List;
import java.math.BigDecimal;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;

@Data
public class OpenMeteoResponseDto {

    private Daily daily;

    @Data
    public static class Daily {

        private List<String> time;

        @JsonProperty("temperature_2m_max")
        private List<BigDecimal> temperature2mMax;

        @JsonProperty("temperature_2m_min")
        private List<BigDecimal> temperature2mMin;

        @JsonProperty("precipitation_sum")
        private List<BigDecimal> precipitationSum;

        @JsonProperty("wind_speed_10m_max")
        private List<BigDecimal> windSpeed10mMax;
    }
}
