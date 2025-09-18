package com.emanuelhonorio.weather.client;

import com.emanuelhonorio.weather.error.exception.LocationNotFoundException;
import com.emanuelhonorio.weather.error.exception.LocationServiceException;
import com.fasterxml.jackson.databind.JsonNode;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class LocationClient {

    private final RestTemplate restTemplate = new RestTemplate();

    public String[] getLatLon(String zipcode) {
        String url = String.format(
                "https://nominatim.openstreetmap.org/search?postalcode=%s&format=json&limit=1",
                zipcode
        );

        try {
            ResponseEntity<JsonNode> response = restTemplate.exchange(
                    url, HttpMethod.GET, new HttpEntity<>(new HttpHeaders()), JsonNode.class);

            JsonNode node = response.getBody();
            if (node != null && node.isArray() && !node.isEmpty()) {
                String lat = node.get(0).get("lat").asText();
                String lon = node.get(0).get("lon").asText();
                return new String[]{lat, lon};
            }
            throw new LocationNotFoundException("Location not found for zipcode: " + zipcode);

        } catch (LocationNotFoundException e) {
            throw e;
        } catch (Exception e) {
            throw new LocationServiceException("Error while fetching coordinates for zipcode: " + zipcode);
        }
    }
}