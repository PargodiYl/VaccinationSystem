public class CitizenDashboardFrame extends javax.swing.JFrame {
    private String userID;

    public CitizenDashboardFrame() {
        initComponents();
    }

    public CitizenDashboardFrame(String uID) {
        this.userID = uID;
        initComponents();
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblTitle = new javax.swing.JLabel();
        btnBook = new javax.swing.JButton();
        btnLogout = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Citizen Dashboard");
        setMinimumSize(new java.awt.Dimension(400, 300));
        getContentPane().setLayout(null);

        lblTitle.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblTitle.setText("Citizen Dashboard");
        getContentPane().add(lblTitle);
        lblTitle.setBounds(110, 40, 180, 30);

        btnBook.setText("Book Appointment");
        btnBook.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBookActionPerformed(evt);
            }
        });
        getContentPane().add(btnBook);
        btnBook.setBounds(100, 110, 180, 40);

        btnLogout.setText("Logout");
        btnLogout.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLogoutActionPerformed(evt);
            }
        });
        getContentPane().add(btnLogout);
        btnLogout.setBounds(100, 170, 180, 40);

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnBookActionPerformed(java.awt.event.ActionEvent evt) {                                        
        new BookingFrame(userID).setVisible(true);
        this.dispose();
    }                                       

    private void btnLogoutActionPerformed(java.awt.event.ActionEvent evt) {                                          
        new LoginFrame().setVisible(true);
        this.dispose();
    }                                         

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBook;
    private javax.swing.JButton btnLogout;
    private javax.swing.JLabel lblTitle;
    // End of variables declaration//GEN-END:variables
}