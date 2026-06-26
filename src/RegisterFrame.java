import javax.swing.JOptionPane;

public class RegisterFrame extends javax.swing.JFrame {
    private RegistrationController ctrl = new RegistrationController();

    public RegisterFrame() {
        initComponents();
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblTitle = new javax.swing.JLabel();
        lblName = new javax.swing.JLabel();
        txtName = new javax.swing.JTextField();
        lblIC = new javax.swing.JLabel();
        txtIC = new javax.swing.JTextField();
        lblContact = new javax.swing.JLabel();
        txtContact = new javax.swing.JTextField();
        lblEmail = new javax.swing.JLabel();
        txtEmail = new javax.swing.JTextField();
        lblPass = new javax.swing.JLabel();
        txtPass = new javax.swing.JPasswordField();
        btnRegister = new javax.swing.JButton();
        btnBack = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Register Account");
        setMinimumSize(new java.awt.Dimension(450, 450));
        getContentPane().setLayout(null);

        lblTitle.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lblTitle.setText("Register New Account");
        getContentPane().add(lblTitle);
        lblTitle.setBounds(140, 20, 180, 25);

        lblName.setText("Full Name:");
        getContentPane().add(lblName);
        lblName.setBounds(50, 70, 100, 25);
        getContentPane().add(txtName);
        txtName.setBounds(160, 70, 220, 25);

        lblIC.setText("IC Number:");
        getContentPane().add(lblIC);
        lblIC.setBounds(50, 110, 100, 25);
        getContentPane().add(txtIC);
        txtIC.setBounds(160, 110, 220, 25);

        lblContact.setText("Contact:");
        getContentPane().add(lblContact);
        lblContact.setBounds(50, 150, 100, 25);
        getContentPane().add(txtContact);
        txtContact.setBounds(160, 150, 220, 25);

        lblEmail.setText("Email:");
        getContentPane().add(lblEmail);
        lblEmail.setBounds(50, 190, 100, 25);
        getContentPane().add(txtEmail);
        txtEmail.setBounds(160, 190, 220, 25);

        lblPass.setText("Password:");
        getContentPane().add(lblPass);
        lblPass.setBounds(50, 230, 100, 25);
        getContentPane().add(txtPass);
        txtPass.setBounds(160, 230, 220, 25);

        btnRegister.setText("Register");
        btnRegister.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegisterActionPerformed(evt);
            }
        });
        getContentPane().add(btnRegister);
        btnRegister.setBounds(160, 290, 100, 30);

        btnBack.setText("Back");
        btnBack.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBackActionPerformed(evt);
            }
        });
        getContentPane().add(btnBack);
        btnBack.setBounds(280, 290, 100, 30);

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnRegisterActionPerformed(java.awt.event.ActionEvent evt) {                                            
        String name = txtName.getText();
        String ic = txtIC.getText();
        String contact = txtContact.getText();
        String email = txtEmail.getText();
        String pass = new String(txtPass.getPassword());

        if (!ctrl.validateICFormat(ic)) {
            JOptionPane.showMessageDialog(this, "Invalid IC format (must be 12 digits).");
            return;
        }
        if (ctrl.checkICExists(ic)) {
            JOptionPane.showMessageDialog(this, "IC already registered. Please login.");
            return;
        }
        if (!ctrl.validatePassword(pass)) {
            JOptionPane.showMessageDialog(this, "Password must be at least 6 characters.");
            return;
        }

        if (ctrl.registerUser(name, ic, contact, email, pass)) {
            JOptionPane.showMessageDialog(this, "Registration successful!");
            new LoginFrame().setVisible(true);
            this.dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Critical System Error: Failed to save.");
        }
    }                                           

    private void btnBackActionPerformed(java.awt.event.ActionEvent evt) {                                        
        new LoginFrame().setVisible(true);
        this.dispose();
    }                                       

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBack;
    private javax.swing.JButton btnRegister;
    private javax.swing.JLabel lblContact;
    private javax.swing.JLabel lblEmail;
    private javax.swing.JLabel lblIC;
    private javax.swing.JLabel lblName;
    private javax.swing.JLabel lblPass;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JTextField txtContact;
    private javax.swing.JTextField txtEmail;
    private javax.swing.JTextField txtIC;
    private javax.swing.JTextField txtName;
    private javax.swing.JPasswordField txtPass;
    // End of variables declaration//GEN-END:variables
}