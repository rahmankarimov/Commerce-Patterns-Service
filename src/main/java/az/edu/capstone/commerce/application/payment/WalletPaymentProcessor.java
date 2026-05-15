package az.edu.capstone.commerce.application.payment;

import az.edu.capstone.commerce.domain.model.Money;
import az.edu.capstone.commerce.domain.model.PaymentMethod;
import az.edu.capstone.commerce.domain.model.PaymentReceipt;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.UUID;

@Component
public class WalletPaymentProcessor implements PaymentProcessor {

    @Override
    public boolean supports(PaymentMethod method) {
        return method == PaymentMethod.WALLET;
    }

    @Override
    public PaymentReceipt authorize(String customerId, Money amount) {
        return new PaymentReceipt("WALLET-" + UUID.randomUUID(), PaymentMethod.WALLET, Instant.now());
    }
}
