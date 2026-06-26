import java.io.*;

public class UserDataFile implements DataHandler {
    private final String USER_FILE = "users.txt";

    // 1. Matches +checkICExists(ic: String) : boolean
    public boolean checkICExists(String ic) {
        try (BufferedReader br = new BufferedReader(new FileReader(USER_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.split("\\|")[1].equals(ic)) return true;
            }
        } catch (IOException e) { /* Ignored if file doesn't exist yet */ }
        return false;
    }

    // 2. Matches +saveUser(userObj: User) : boolean
    public boolean saveUser(User userObj) {
        try (FileWriter fw = new FileWriter(USER_FILE, true)) {
            fw.write(userObj.getName() + "|" + userObj.getIc() + "|" + userObj.getContact() + "|" + 
                     userObj.getEmail() + "|" + userObj.getPass() + "|" + userObj.getRole() + "\n");
            return true;
        } catch (IOException e) {
            return false; // E1 - Storage I/O Failure
        }
    }
    
    // Required by the <<interface>> DataHandler implementation
    @Override public void readData() {}
    @Override public void writeData() {}
}