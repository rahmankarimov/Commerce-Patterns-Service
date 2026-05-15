package az.edu.capstone.commerce.domain.model;

import java.time.Instant;
import java.util.Objects;

public record PaymentReceipt(String authorizationCode, PaymentMethod method, Instant authorizedAt) {

    public PaymentReceipt {
        Objects.requireNonNull(authorizationCode, "authorizationCode is required");
        Objects.requireNonNull(method, "method is required");
        Objects.requireNonNull(authorizedAt, "authorizedAt is required");
    }
}
