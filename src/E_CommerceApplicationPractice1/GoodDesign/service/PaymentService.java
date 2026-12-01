package E_CommerceApplicationPractice1.GoodDesign.service;

import E_CommerceApplicationPractice1.GoodDesign.interfaces.PaymentProcessor;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PaymentService {

    private final Map<String , PaymentProcessor> processors = new HashMap<>();

    public PaymentService(List<PaymentProcessor> availableProcessors) {
        for(PaymentProcessor processor : availableProcessors) {
            if(processors.put(processor.supports(), processor) != null) {
                throw new IllegalArgumentException(
                        "Duplicate payment method: " + processor.supports()
                );
            }
        }
    }

    public void ProcessPayment(String paymentMethod,
                               String paymentDetails,
                                double amount) {

        PaymentProcessor processor = processors.get(paymentMethod);

        if(processor == null) {
            throw new IllegalArgumentException(
                    "No Such Payment method exists"
            );
        }

        processor.processPayment(paymentDetails, amount);

    }
}
