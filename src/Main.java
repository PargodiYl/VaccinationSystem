import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("=== Vaccination Appointment System ===");
        System.out.println("1. Login\n2. Register");
        int choice = getIntInput(sc);

        if (choice == 2) {
            RegistrationUI regUI = new RegistrationUI();
            regUI.selectRegister();
        } else if (choice == 1) {
            // General Polymorphism (Parent Reference to Child Instantiation)
            // Upcasting Admin or User to Account
            Account loggedInUser = authenticate(sc);

            if (loggedInUser != null) {
                // Downcasting and determining specific view based on Runtime Polymorphism
                if (loggedInUser instanceof Admin) {
                    Admin adminUser = (Admin) loggedInUser;
                    AdminUI adminUI = new AdminUI();
                    adminUI.showMenu(sc);
                } else if (loggedInUser instanceof User) {
                    BookingUI bookingUI = new BookingUI();
                    bookingUI.selectBookAppointment(sc, loggedInUser.getIc());
                }
            }
        }
    }

    private static Account authenticate(Scanner sc) {
        System.out.print("Enter IC (or 'admin' for admin portal): ");
        String ic = sc.next();
        System.out.print("Enter Password: ");
        String pass = sc.next();

        if (ic.equals("admin") && pass.equals("admin123")) {
            
            // Superclass Reference = new Subclass Object();
            Account adminAccount = new Admin("System Admin", "admin", "000", "admin@sys.com", "admin123");
            
            return adminAccount; 
            
        } else {
            try (java.io.BufferedReader br = new java.io.BufferedReader(new java.io.FileReader("users.txt"))) {
                String line;
                while ((line = br.readLine()) != null) {
                    String[] data = line.split("\\|");
                    if (data.length >= 6 && data[1].equals(ic) && data[4].equals(pass)) {
                        System.out.println("Login Successful! Welcome, " + data[0] + ".\n");
                        
                        // Superclass Reference = new Subclass Object();
                        Account userAccount = new User(data[0], data[1], data[2], data[3], data[4]);
                        
                        return userAccount;
                    }
                }
            } catch (java.io.IOException e) { 
                // Ignore if file doesn't exist
            }
            
            System.out.println("Error: Invalid IC or Password. Please try again or register first.\n");
            return null;
        }
    }

    // NFR-03 Usability: Input sanitization preventing InputMismatchException
    public static int getIntInput(Scanner sc) {
        while (true) {
            try {
                return Integer.parseInt(sc.next());
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Please enter a number: ");
            }
        }
    }
}
