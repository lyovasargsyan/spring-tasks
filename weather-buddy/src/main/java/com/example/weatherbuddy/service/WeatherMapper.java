package com.example.weatherbuddy.service;

import com.example.weatherbuddy.dto.CurrentWeather;
import com.example.weatherbuddy.dto.provider.ForecastResponse;
import com.example.weatherbuddy.exception.ProviderDataException;
import com.example.weatherbuddy.exception.TaskNotImplementedException;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;

/**
 * Provider DTO (ForecastResponse) -> application DTO (CurrentWeather).
 */
@Component
public class WeatherMapper {

    public CurrentWeather toCurrentWeather(ForecastResponse response) {
        // TODO 2: Response mapping.
        // 1. If the response, "current", "current_units", "utc_offset_seconds" or any value we need
        //    (time, temperature_2m, precipitation, weather_code, wind_speed_10m and their units)
        //    is missing (null), throw new ProviderDataException("...").
        //    Never use 0 for missing weather: 0 °C is real weather.
        // 2. "current.time" is local time WITHOUT an offset, for example "2026-12-05T12:15".
        //    Build the full timestamp:
        //        LocalDateTime.parse(time)
        //            .atOffset(ZoneOffset.ofTotalSeconds(utcOffsetSeconds))
        // 3. Return new CurrentWeather(...) with latitude, longitude, the timestamp,
        //    timezone, timezone_abbreviation, the three values with their units, and weather_code.
        // Use LocationMapper as your example.
        if(response == null || response.current() == null
                || response.currentUnits() == null || response.utcOffsetSeconds() == null
                || response.current().time() == null || response.current().temperature2m() == null
                || response.current().precipitation() == null || response.current().weatherCode() == null
                || response.current().windSpeed10m() == null || response.timezoneAbbreviation() == null
        ){
            throw new ProviderDataException("Missing some data.");
        }

        OffsetDateTime timestamp =  LocalDateTime.parse(response.current().time())
                .atOffset(ZoneOffset.ofTotalSeconds(response.utcOffsetSeconds()));

        return new CurrentWeather(response.latitude(), response.longitude(),
                timestamp, response.timezone(), response.timezoneAbbreviation(),
                response.current().temperature2m(), response.currentUnits().temperature2m(),
                response.current().precipitation(), response.currentUnits().precipitation(),
                response.current().windSpeed10m(), response.currentUnits().windSpeed10m(),
                response.current().weatherCode());




    }
}
