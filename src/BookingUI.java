import java.util.List;
import java.util.Scanner;

class BookingUI {
    private BookingController ctrl = new BookingController();

    // Main booking flow method
    public void selectBookAppointment(Scanner sc, String userID) {
        if (ctrl.checkActiveAppointment(userID)) {
            displayError("You already have an active appointment. Please cancel it before re-booking.");
            return;
        }

        // 1. Centre Selection
        List<VaccinationCentre> centres = ctrl.getActiveCentres();
        displayCentres(centres);
        int cIndex = Main.getIntInput(sc) - 1;
        if (cIndex < 0 || cIndex >= centres.size()) {
            displayError("Invalid selection. Returning to menu..."); return;
        }
        String centreID = centres.get(cIndex).getCentreID();

        // 2. Date Selection
        List<String> dates = ctrl.getAvailableDates(centreID);
        displayDates(dates);
        int dIndex = Main.getIntInput(sc) - 1;
        if (dIndex < 0 || dIndex >= dates.size()) {
            displayError("Invalid selection. Returning to menu..."); return;
        }
        String date = dates.get(dIndex);

        // 3. Time Slot Selection
        List<String> slots = ctrl.getAvailableTimeSlots(centreID, date);
        if (slots.isEmpty()) {
            displayError("No slots available for this date.");
            return;
        }
        displayTimeSlots(slots);
        int sIndex = Main.getIntInput(sc) - 1;
        if (sIndex < 0 || sIndex >= slots.size()) {
            displayError("Invalid selection. Returning to menu..."); return;
        }
        String slot = slots.get(sIndex);

        // 4. Vaccine Selection
        promptVaccineSelection();
        int vIndex = Main.getIntInput(sc);
        String vacType = (vIndex == 2) ? "Sinovac" : "Pfizer";

        // Process Booking
        String status = ctrl.processBooking(userID, centreID, date, slot, vacType);
        
        if (status.equals("E1")) {
            displayError("Selected vaccine (" + vacType + ") is out of stock at this location.");
        } else if (status.equals("E2")) {
            displayError("Booking failed due to system error. Please try again.");
        } else {
            displaySuccess("Appointment Confirmed! ID: " + status);
        }
    }

    public void displayCentres(List<VaccinationCentre> centreList) {
        System.out.println("\nAvailable Centres:");
        for (int i = 0; i < centreList.size(); i++) {
            System.out.println((i + 1) + ". Centre ID: " + centreList.get(i).getCentreID());
        }
        System.out.print("Select Centre (Enter number): ");
    }

    public void displayDates(List<String> dateList) {
        System.out.println("\nAvailable Dates:");
        for (int i = 0; i < dateList.size(); i++) {
            System.out.println((i + 1) + ". " + dateList.get(i));
        }
        System.out.print("Select date (Enter number): ");
    }

    public void displayTimeSlots(List<String> slotList) {
        System.out.println("\nAvailable Slots:");
        for (int i = 0; i < slotList.size(); i++) {
            System.out.println((i + 1) + ". " + slotList.get(i));
        }
        System.out.print("Select time slot (Enter number): ");
    }

    public void promptVaccineSelection() {
        System.out.println("\nAvailable Vaccines:");
        System.out.println("1. Pfizer");
        System.out.println("2. Sinovac");
        System.out.print("Select Vaccine (Enter number): ");
    }

    public void displayError(String msg) {
        System.out.println("\n[ERROR] " + msg);
    }

    public void displaySuccess(String msg) {
        System.out.println("\n[SUCCESS] " + msg);
    }
}