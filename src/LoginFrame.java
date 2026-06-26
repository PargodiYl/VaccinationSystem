import javax.swing.JOptionPane;
import java.io.BufferedReader;
import java.io.FileReader;

public class LoginFrame extends javax.swing.JFrame {

    public LoginFrame() {
        initComponents();
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblTitle = new javax.swing.JLabel();
        lblIC = new javax.swing.JLabel();
        txtIC = new javax.swing.JTextField();
        lblPass = new javax.swing.JLabel();
        txtPass = new javax.swing.JPasswordField();
        btnLogin = new javax.swing.JButton();
        btnRegister = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Vaccination Appointment System");
        setMinimumSize(new java.awt.Dimension(450, 350));
        getContentPane().setLayout(null);

        lblTitle.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblTitle.setText("System Login");
        getContentPane().add(lblTitle);
        lblTitle.setBounds(160, 40, 150, 30);

        lblIC.setText("IC Number:");
        getContentPane().add(lblIC);
        lblIC.setBounds(70, 100, 100, 25);
        getContentPane().add(txtIC);
        txtIC.setBounds(180, 100, 180, 25);

        lblPass.setText("Password:");
        getContentPane().add(lblPass);
        lblPass.setBounds(70, 150, 100, 25);
        getContentPane().add(txtPass);
        txtPass.setBounds(180, 150, 180, 25);

        btnLogin.setText("Login");
        btnLogin.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLoginActionPerformed(evt);
            }
        });
        getContentPane().add(btnLogin);
        btnLogin.setBounds(180, 210, 80, 30);

        btnRegister.setText("Register");
        btnRegister.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegisterActionPerformed(evt);
            }
        });
        getContentPane().add(btnRegister);
        btnRegister.setBounds(270, 210, 90, 30);

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnLoginActionPerformed(java.awt.event.ActionEvent evt) {                                         
        String ic = txtIC.getText();
        String pass = new String(txtPass.getPassword());

        if (ic.equals("admin") && pass.equals("admin123")) {
            new AdminDashboardFrame().setVisible(true);
            this.dispose();
        } else {
            boolean loggedIn = false;
            try (BufferedReader br = new BufferedReader(new FileReader("users.txt"))) {
                String line;
                while ((line = br.readLine()) != null) {
                    String[] data = line.split("\\|");
                    if (data.length >= 6 && data[1].equals(ic) && data[4].equals(pass)) {
                        loggedIn = true;
                        new CitizenDashboardFrame(ic).setVisible(true);
                        this.dispose();
                        break;
                    }
                }
            } catch (Exception e) { }
            
            if (!loggedIn) {
                JOptionPane.showMessageDialog(this, "Invalid IC or Password.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }                                        

    private void btnRegisterActionPerformed(java.awt.event.ActionEvent evt) {                                            
        new RegisterFrame().setVisible(true);
        this.dispose();
    }                                           

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new LoginFrame().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnLogin;
    private javax.swing.JButton btnRegister;
    private javax.swing.JLabel lblIC;
    private javax.swing.JLabel lblPass;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JTextField txtIC;
    private javax.swing.JPasswordField txtPass;
    // End of variables declaration//GEN-END:variables
}