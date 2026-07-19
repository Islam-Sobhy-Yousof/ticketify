package com.eladly.ticketify.utils;


import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Component;

import java.util.UUID;


public final class JwtServiceUtil {
    public static UUID getUserUUID(Jwt jwt){
        return UUID.fromString(jwt.getSubject());
    }
}
