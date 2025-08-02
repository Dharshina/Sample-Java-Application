package sample_app.Sample.App;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class DatabaseService {
    private static final Logger log = LoggerFactory.getLogger(DatabaseService.class);

    public void query(String sql) {
        if (sql.contains("2")) {
            log.error("Failed to execute query: Connection timed out.");
        } else if (sql.contains("4")) {
            log.error("SQLException: Deadlock detected while processing transaction ID 4567.");
        } else {
            log.info("Query executed successfully: {}", sql);
        }
    }
}
