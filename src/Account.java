public abstract class Account {
    // Encapsulation: Protected modifiers for subclasses, but accessed via public getters
    protected String name;
    protected String ic;
    protected String contact;
    protected String email;
    protected String pass;

    public Account(String name, String ic, String contact, String email, String pass) {
        this.name = name;
        this.ic = ic;
        this.contact = contact;
        this.email = email;
        this.pass = pass;
    }

    // Encapsulation: Getters
    public String getName() { return name; }
    public String getIc() { return ic; }
    public String getContact() { return contact; }
    public String getEmail() { return email; }
    public String getPass() { return pass; }

    // Abstraction: Abstract method to be overridden by subclasses (Runtime Polymorphism)
    public abstract String getRole(); 
}