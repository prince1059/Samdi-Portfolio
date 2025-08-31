package com.project.hamroGunaso.services;


import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.*;

import java.net.URI;
import java.net.URISyntaxException;

@Service
@Slf4j
public class SparrowSmsService implements SmsService {

    private final String SPARROW_API_URL = "https://api.sparrowsms.com/v2/sms/";
    private final String SPARROW_API_KEY = "YOUR_API_KEY_HERE"; // environment variable ma store garna ramro

    private final RestTemplate restTemplate = new RestTemplate();

    @Override
    public void sendSms(String phoneNumber, String message) {
        try {
            URI uri = new URI(SPARROW_API_URL);

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.set("Authorization", "Bearer " + SPARROW_API_KEY);

            String jsonBody = String.format(
                    "{\"sender\":\"HAMROGUNASO\",\"message\":\"%s\",\"recipients\":[\"%s\"]}",
                    message, phoneNumber);

            HttpEntity<String> request = new HttpEntity<>(jsonBody, headers);

            ResponseEntity<String> response = restTemplate.postForEntity(uri, request, String.class);

            if (response.getStatusCode().is2xxSuccessful()) {
                log.info("SMS sent successfully to {}", phoneNumber);
            } else {
                log.warn("Failed to send SMS to {}. Status: {}", phoneNumber, response.getStatusCode());
            }

        } catch (URISyntaxException ex) {
            log.error("Invalid SMS API URL", ex);
        } catch (Exception ex) {
            log.error("Error sending SMS to {}: {}", phoneNumber, ex.getMessage());
        }
    }
}
