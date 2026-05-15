package az.edu.capstone.commerce.application.inventory;

public record ReservationRequest(String sku, int quantity) {
    public ReservationRequest {
        if (quantity <= 0) {
            throw new IllegalArgumentException("quantity must be positive");
        }
    }
}
