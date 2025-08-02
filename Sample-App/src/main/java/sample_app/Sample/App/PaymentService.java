package sample_app.Sample.App;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class PaymentService {
    private static final Logger log = LoggerFactory.getLogger(PaymentService.class);

    public void processPayment(PaymentProcessor processor) {
        if (processor == null) {
            log.error("NullPointerException: Cannot invoke \"PaymentProcessor.process()\" because \"processor\" is null");
            return;
        }
        processor.process();
    }
}

class PaymentProcessor {
    public void process() {
        System.out.println("Processing payment...");
    }
}

