package com.project.hamroGunaso.services;

import org.springframework.stereotype.Service;
import com.twilio.type.PhoneNumber;
import com.twilio.rest.api.v2010.account.Message;


@Service
public class WhatsAppService {

    public void sendWhatsApp(String phoneNumber, String message) {
        // Twilio WhatsApp
        Message.creator(
            new PhoneNumber("whatsapp:" + phoneNumber),
            new PhoneNumber("whatsapp:" + System.getenv("TWILIO_NUMBER")),
            message
        ).create();
    }
}

