package az.edu.capstone.commerce.infrastructure.fulfillment;

import java.math.BigDecimal;
import java.util.UUID;

public record ExternalShipmentRequest(UUID orderId, String customerReference, int itemCount, BigDecimal declaredValue) {
}
