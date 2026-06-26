import javax.swing.JOptionPane;

public class ReportFrame extends javax.swing.JFrame {
    private ReportController ctrl = new ReportController();

    public ReportFrame() {
        initComponents();
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblTitle = new javax.swing.JLabel();
        lblDate = new javax.swing.JLabel();
        txtDate = new javax.swing.JTextField();
        btnGenerate = new javax.swing.JButton();
        btnBack = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtDisplay = new javax.swing.JTextArea();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Generate Daily Report");
        setMinimumSize(new java.awt.Dimension(500, 400));
        getContentPane().setLayout(null);

        lblTitle.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lblTitle.setText("Daily Operational Report");
        getContentPane().add(lblTitle);
        lblTitle.setBounds(150, 20, 200, 25);

        lblDate.setText("Target Date ('today' or dd/MM/yyyy):");
        getContentPane().add(lblDate);
        lblDate.setBounds(40, 70, 220, 25);
        getContentPane().add(txtDate);
        txtDate.setBounds(260, 70, 160, 25);

        btnGenerate.setText("Generate");
        btnGenerate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGenerateActionPerformed(evt);
            }
        });
        getContentPane().add(btnGenerate);
        btnGenerate.setBounds(230, 110, 90, 30);

        btnBack.setText("Back");
        btnBack.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBackActionPerformed(evt);
            }
        });
        getContentPane().add(btnBack);
        btnBack.setBounds(330, 110, 90, 30);

        txtDisplay.setEditable(false);
        txtDisplay.setColumns(20);
        txtDisplay.setRows(5);
        jScrollPane1.setViewportView(txtDisplay);

        getContentPane().add(jScrollPane1);
        jScrollPane1.setBounds(40, 160, 400, 170);

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnGenerateActionPerformed(java.awt.event.ActionEvent evt) {                                            
        String date = txtDate.getText();
        try {
            DailyReport rep = ctrl.generateReport(date);
            
            StringBuilder sb = new StringBuilder();
            if (rep.getTotalBookings() == 0) {
                sb.append("[WARNING] No transactional data found for ").append(date).append(".\n");
            }
            sb.append("---------------------------------\n");
            sb.append("         DAILY REPORT            \n");
            sb.append("---------------------------------\n");
            sb.append("Total Bookings : ").append(rep.getTotalBookings()).append("\n");
            sb.append("Remaining Stock: ").append(rep.getRemainingStock()).append("\n");
            sb.append("---------------------------------\n");
            
            txtDisplay.setText(sb.toString());
            JOptionPane.showMessageDialog(this, "Report generation complete.", "Success", JOptionPane.INFORMATION_MESSAGE);
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Input Error", JOptionPane.ERROR_MESSAGE);
        } catch (RuntimeException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "System Error", JOptionPane.ERROR_MESSAGE);
        }
    }                                           

    private void btnBackActionPerformed(java.awt.event.ActionEvent evt) {                                        
        new AdminDashboardFrame().setVisible(true);
        this.dispose();
    }                                       

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBack;
    private javax.swing.JButton btnGenerate;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblDate;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JTextField txtDate;
    private javax.swing.JTextArea txtDisplay;
    // End of variables declaration//GEN-END:variables
}