package sample_app.Sample.App;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SampleAppApplication {
    private static final Logger log = LoggerFactory.getLogger(SampleAppApplication.class);

    public static void main(String[] args) throws InterruptedException {
        log.info("Application started successfully.");

        DatabaseService db = new DatabaseService();
        PaymentService payments = new PaymentService();

        for (int i = 0; i < 5; i++) {
            Thread.sleep(2000);
            db.query("SELECT * FROM users WHERE id=" + i);

            if (i == 2) {
                payments.processPayment(null); // triggers NPE
            }
        }
    }
}
