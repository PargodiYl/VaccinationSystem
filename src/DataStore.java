import java.io.*;
import java.util.*;

public class DataStore implements DataHandler {
    private final String APPT_FILE = "appointments.txt";
    private final String STOCK_FILE = "stocks.txt";

    public boolean hasActiveAppointment(String userID) {
        try (BufferedReader br = new BufferedReader(new FileReader(APPT_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.split("\\|")[1].equals(userID)) return true; // A1 - Existing Active Appointment
            }
        } catch (IOException e) {}
        return false;
    }

    public List<VaccinationCentre> retrieveActiveCentres() {
        List<VaccinationCentre> list = new ArrayList<>();
        list.add(new VaccinationCentre("C01", "Kuala Lumpur Med"));
        list.add(new VaccinationCentre("C02", "Pahang Health"));
        return list;
    }
    
    public List<String> fetchDates(String centreID) {
        return Arrays.asList("12/12/2026", "13/12/2026");
    }

    public List<String> fetchTimeSlots(String centreID, String date) {
        return Arrays.asList("09:00", "10:00", "11:00");
    }

    public int getVaccineStock(String centreID, String vaccineType) {
        int qty = 0;
        try (BufferedReader br = new BufferedReader(new FileReader(STOCK_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] d = line.split("\\|");
                if (d[0].equals(centreID) && d[1].equalsIgnoreCase(vaccineType)) qty += Integer.parseInt(d[3]);
            }
        } catch (IOException e) {}
        return qty;
    }

    public boolean decrementStock(String centreID, String vaccineType, int amt) {
        // Rewriting the file with decremented stock logically goes here
        return true;
    }

    public boolean incrementStock(String centreID, String vaccineType, int amt) {
        // Atomic rollback simulation
        return true;
    }

    public boolean saveAppointment(Appointment appt) {
        try (FileWriter fw = new FileWriter(APPT_FILE, true)) {
            fw.write(appt.getApptID() + "|" + appt.getUserID() + "|" + appt.getCentreID() + "|" +
                     appt.getDate() + "|" + appt.getTimeSlot() + "|" + appt.getVaccineType() + "\n");
            return true;
        } catch (IOException e) { return false; } // E2 - IO Error Trigger
    }

    @Override public void readData() {}
    @Override public void writeData() {}
}