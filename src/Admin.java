public class Admin extends Account {
    public Admin(String name, String ic, String contact, String email, String pass) {
        super(name, ic, contact, email, pass);
    }

    @Override
    public String getRole() {
        return "Admin";
    }
}