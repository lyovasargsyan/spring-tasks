package com.example.weatherbuddy.service;

import com.example.weatherbuddy.exception.TaskNotImplementedException;
import org.springframework.stereotype.Component;
import java.util.Map;

/**
 * Turns a WMO weather code from Open-Meteo into readable text.
 * The table is in the docs: https://open-meteo.com/en/docs (section "WMO Weather interpretation codes").
 */
@Component
public class WeatherCodeDescriber {
    private static final Map<Integer, String> WEATHER_CODES = Map.ofEntries(
            Map.entry(0, "Clear sky"),
            Map.entry(1, "Mainly clear"),
            Map.entry(2, "Partly cloudy"),
            Map.entry(3, "Overcast"),
            Map.entry(45, "Fog"),
            Map.entry(48, "Depositing rime fog"),
            Map.entry(51, "Light drizzle"),
            Map.entry(53, "Moderate drizzle"),
            Map.entry(55, "Dense drizzle"),
            Map.entry(56, "Light freezing drizzle"),
            Map.entry(57, "Dense freezing drizzle"),
            Map.entry(61, "Slight rain"),
            Map.entry(63, "Moderate rain"),
            Map.entry(65, "Heavy rain"),
            Map.entry(66, "Light freezing rain"),
            Map.entry(67, "Heavy freezing rain"),
            Map.entry(71, "Slight snowfall"),
            Map.entry(73, "Moderate snowfall"),
            Map.entry(75, "Heavy snowfall"),
            Map.entry(77, "Snow grains"),
            Map.entry(80, "Slight rain showers"),
            Map.entry(81, "Moderate rain showers"),
            Map.entry(82, "Violent rain showers"),
            Map.entry(85, "Slight snow showers"),
            Map.entry(86, "Heavy snow showers"),
            Map.entry(95, "Thunderstorm"),
            Map.entry(96, "Thunderstorm with slight hail"),
            Map.entry(97, "Heavy thunderstorm"),
            Map.entry(99, "Thunderstorm with heavy hail")
    );

    public String describe(int weatherCode) {
        // TODO 3: Weather description.
        // Return the text from the Open-Meteo table, for example:
        //     0 -> "Clear sky"         3 -> "Overcast"        45 -> "Fog"
        //    61 -> "Slight rain"      63 -> "Moderate rain"   71 -> "Slight snowfall"
        //    95 -> "Thunderstorm"
        // Cover every code in the table (a switch expression works well).
        // Fallback for any other code:
        //     "Unknown weather (code " + weatherCode + ")"
        return WEATHER_CODES.getOrDefault(weatherCode, "Unknown weather (code " + weatherCode + ")");
    }
}
