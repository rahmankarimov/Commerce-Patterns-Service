package az.edu.capstone.commerce.application.payment;

import az.edu.capstone.commerce.domain.model.Money;
import az.edu.capstone.commerce.domain.model.PaymentMethod;
import az.edu.capstone.commerce.domain.model.PaymentReceipt;

public interface PaymentProcessor {
    boolean supports(PaymentMethod method);

    PaymentReceipt authorize(String customerId, Money amount);
}
