import java.util.Scanner;

class RegistrationUI {
    private RegistrationController ctrl = new RegistrationController();
    
    // State variables to hold inputs (matching the void return types in UML)
    private String tempName, tempIc, tempContact, tempEmail, tempPass;

    // --- CLASS DIAGRAM METHODS ---
    public void displayPrompt(String prompt) {
        System.out.print(prompt + ": ");
    }

    public void inputName(String name) { this.tempName = name; }
    public void inputIC(String ic) { this.tempIc = ic; }
    public void inputContactDetails(String contact, String email) { 
        this.tempContact = contact; 
        this.tempEmail = email; 
    }
    public void inputPassword(String pass) { this.tempPass = pass; }

    public void displayError(String errorMessage) {
        System.out.println("\n[ERROR] " + errorMessage);
    }

    public void displayMessage(String message) {
        System.out.println("\n[SYSTEM] " + message);
    }

    // Main UML method coordinating the sequence diagram flow
    public void selectRegister() {
        Scanner sc = new Scanner(System.in);
        
        displayPrompt("Enter full name");
        inputName(sc.nextLine());

        while (true) {
            displayPrompt("Enter 12-digit IC");
            String ic = sc.nextLine();
            if (!ctrl.validateICFormat(ic)) {
                displayError("Invalid IC format");
            } else {
                inputIC(ic);
                break;
            }
        }

        if (ctrl.checkICExists(tempIc)) {
            displayError("Error: IC already registered. Please proceed to login.");
            return;
        }

        displayPrompt("Enter contact number");
        String contact = sc.nextLine();
        displayPrompt("Enter email address");
        String email = sc.nextLine();
        inputContactDetails(contact, email);

        while (true) {
            displayPrompt("Enter secure password (min 6 chars)");
            String pass = sc.nextLine();
            if (!ctrl.validatePassword(pass)) {
                displayError("Security Error: Password must be at least 6 characters");
            } else {
                inputPassword(pass);
                break;
            }
        }

        boolean success = ctrl.registerUser(tempName, tempIc, tempContact, tempEmail, tempPass);
        if (success) {
            displayMessage("Registration successful. You may now log in.");
        } else {
            displayError("Critical System Error: Registration failed to save. Please contact administrator");
        }
    }
}