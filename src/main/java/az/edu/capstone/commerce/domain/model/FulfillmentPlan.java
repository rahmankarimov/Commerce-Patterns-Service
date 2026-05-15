package az.edu.capstone.commerce.domain.model;

import java.util.Objects;

public record FulfillmentPlan(String trackingId, boolean manualReviewRequired, String message) {

    public FulfillmentPlan {
        Objects.requireNonNull(trackingId, "trackingId is required");
        Objects.requireNonNull(message, "message is required");
    }

    public static FulfillmentPlan scheduled(String trackingId) {
        return new FulfillmentPlan(trackingId, false, "Shipment scheduled");
    }

    public static FulfillmentPlan manualReview(String reason) {
        return new FulfillmentPlan("MANUAL-REVIEW", true, reason);
    }
}
