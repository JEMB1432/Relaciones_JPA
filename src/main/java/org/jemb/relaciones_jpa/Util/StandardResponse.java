package org.jemb.relaciones_jpa.Util;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.Map;

public class StandardResponse {
    public static ResponseEntity<?> toStandartResponse(HttpStatus code, String message, Object body) {
        return ResponseEntity.status(code).body(Map.of(
                "code", code.value(),
                "message", message,
                "data", body
        ));
    }
}
