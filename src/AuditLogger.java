import java.io.*;
import java.util.Date;

public class AuditLogger {
    public boolean logTransaction(String action, Appointment appt) {
        try (FileWriter fw = new FileWriter("audit.txt", true)) {
            fw.write(new Date().toString() + " | " + action + " | " + appt.getApptID() + "\n");
            return true;
        } catch (IOException e) { return false; }
    }
}
