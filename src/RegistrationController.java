public class RegistrationController {
    private UserDataFile db = new UserDataFile();

    public boolean validateICFormat(String ic) {
        return ic != null && ic.matches("\\d{12}"); // Must be exactly 12 digits
    }

    public boolean checkICExists(String ic) {
        return db.checkICExists(ic);
    }

    public boolean validatePassword(String pass) {
        return pass != null && pass.length() >= 6; // Weak Password constraint
    }

    public boolean registerUser(String name, String ic, String contact, String email, String pass) {
        User userObj = new User(name, ic, contact, email, pass);
        return db.saveUser(userObj);
    }
}
