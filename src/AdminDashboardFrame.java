public class AdminDashboardFrame extends javax.swing.JFrame {

    public AdminDashboardFrame() {
        initComponents();
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblTitle = new javax.swing.JLabel();
        btnManageStock = new javax.swing.JButton();
        btnReport = new javax.swing.JButton();
        btnLogout = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Admin Dashboard");
        setMinimumSize(new java.awt.Dimension(400, 300));
        getContentPane().setLayout(null);

        lblTitle.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblTitle.setText("Admin Dashboard");
        getContentPane().add(lblTitle);
        lblTitle.setBounds(110, 30, 180, 30);

        btnManageStock.setText("Manage Stock");
        btnManageStock.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnManageStockActionPerformed(evt);
            }
        });
        getContentPane().add(btnManageStock);
        btnManageStock.setBounds(100, 90, 180, 40);

        btnReport.setText("Generate Daily Report");
        btnReport.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnReportActionPerformed(evt);
            }
        });
        getContentPane().add(btnReport);
        btnReport.setBounds(100, 150, 180, 40);

        btnLogout.setText("Logout");
        btnLogout.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLogoutActionPerformed(evt);
            }
        });
        getContentPane().add(btnLogout);
        btnLogout.setBounds(100, 210, 180, 30);

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnManageStockActionPerformed(java.awt.event.ActionEvent evt) {                                               
        new ManageStockFrame().setVisible(true);
        this.dispose();
    }                                              

    private void btnReportActionPerformed(java.awt.event.ActionEvent evt) {                                          
        new ReportFrame().setVisible(true);
        this.dispose();
    }                                         

    private void btnLogoutActionPerformed(java.awt.event.ActionEvent evt) {                                          
        new LoginFrame().setVisible(true);
        this.dispose();
    }                                         

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnLogout;
    private javax.swing.JButton btnManageStock;
    private javax.swing.JButton btnReport;
    private javax.swing.JLabel lblTitle;
    // End of variables declaration//GEN-END:variables
}