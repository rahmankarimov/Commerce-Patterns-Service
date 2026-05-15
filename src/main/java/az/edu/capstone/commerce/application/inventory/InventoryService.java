package az.edu.capstone.commerce.application.inventory;

import az.edu.capstone.commerce.domain.model.Product;

import java.util.List;

public interface InventoryService {
    List<Product> reserve(List<ReservationRequest> requests);
}
