import javax.swing.JOptionPane;

public class ManageStockFrame extends javax.swing.JFrame {
    private StockController ctrl = new StockController();

    public ManageStockFrame() {
        initComponents();
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblTitle = new javax.swing.JLabel();
        lblCentre = new javax.swing.JLabel();
        txtCentre = new javax.swing.JTextField();
        lblVacName = new javax.swing.JLabel();
        txtVacName = new javax.swing.JTextField();
        lblBatch = new javax.swing.JLabel();
        txtBatch = new javax.swing.JTextField();
        lblQty = new javax.swing.JLabel();
        txtQty = new javax.swing.JTextField();
        lblExp = new javax.swing.JLabel();
        txtExp = new javax.swing.JTextField();
        btnSave = new javax.swing.JButton();
        btnBack = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Manage Vaccine Stock");
        setMinimumSize(new java.awt.Dimension(450, 450));
        getContentPane().setLayout(null);

        lblTitle.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lblTitle.setText("Manage Vaccine Stock");
        getContentPane().add(lblTitle);
        lblTitle.setBounds(130, 20, 200, 25);

        lblCentre.setText("Centre ID:");
        getContentPane().add(lblCentre);
        lblCentre.setBounds(50, 70, 100, 25);
        getContentPane().add(txtCentre);
        txtCentre.setBounds(160, 70, 220, 25);

        lblVacName.setText("Vaccine Name:");
        getContentPane().add(lblVacName);
        lblVacName.setBounds(50, 110, 100, 25);
        getContentPane().add(txtVacName);
        txtVacName.setBounds(160, 110, 220, 25);

        lblBatch.setText("Batch Number:");
        getContentPane().add(lblBatch);
        lblBatch.setBounds(50, 150, 100, 25);
        getContentPane().add(txtBatch);
        txtBatch.setBounds(160, 150, 220, 25);

        lblQty.setText("Quantity:");
        getContentPane().add(lblQty);
        lblQty.setBounds(50, 190, 100, 25);
        getContentPane().add(txtQty);
        txtQty.setBounds(160, 190, 220, 25);

        lblExp.setText("Expiry (dd/MM/yyyy):");
        getContentPane().add(lblExp);
        lblExp.setBounds(30, 230, 130, 25);
        getContentPane().add(txtExp);
        txtExp.setBounds(160, 230, 220, 25);

        btnSave.setText("Save Stock");
        btnSave.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSaveActionPerformed(evt);
            }
        });
        getContentPane().add(btnSave);
        btnSave.setBounds(160, 290, 100, 30);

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

    private void btnSaveActionPerformed(java.awt.event.ActionEvent evt) {                                        
        try {
            String cid = txtCentre.getText();
            String vname = txtVacName.getText();
            String batch = txtBatch.getText();
            int qty = Integer.parseInt(txtQty.getText());
            String exp = txtExp.getText();

            String res = ctrl.addStock(cid, vname, batch, qty, exp);
            JOptionPane.showMessageDialog(this, res);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Quantity must be a valid integer.", "Format Error", JOptionPane.ERROR_MESSAGE);
        }
    }                                       

    private void btnBackActionPerformed(java.awt.event.ActionEvent evt) {                                        
        new AdminDashboardFrame().setVisible(true);
        this.dispose();
    }                                       

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBack;
    private javax.swing.JButton btnSave;
    private javax.swing.JLabel lblBatch;
    private javax.swing.JLabel lblCentre;
    private javax.swing.JLabel lblExp;
    private javax.swing.JLabel lblQty;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JLabel lblVacName;
    private javax.swing.JTextField txtBatch;
    private javax.swing.JTextField txtCentre;
    private javax.swing.JTextField txtExp;
    private javax.swing.JTextField txtQty;
    private javax.swing.JTextField txtVacName;
    // End of variables declaration//GEN-END:variables
}