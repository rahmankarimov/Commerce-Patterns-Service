package az.edu.capstone.commerce.application.fulfillment;

import az.edu.capstone.commerce.domain.model.FulfillmentPlan;
import az.edu.capstone.commerce.domain.model.Order;

public interface FulfillmentGateway {
    FulfillmentPlan schedule(Order order);
}
