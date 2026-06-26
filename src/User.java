public class User extends Account {
    public User(String name, String ic, String contact, String email, String pass) {
        // Superclass Constructor Invocation
        super(name, ic, contact, email, pass);
    }

    // Run-Time Polymorphism (Method Overriding)
    @Override
    public String getRole() {
        return "User";
    }
}