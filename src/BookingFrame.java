import javax.swing.JOptionPane;

public class BookingFrame extends javax.swing.JFrame {
    private String userID;
    private BookingController ctrl = new BookingController();

    public BookingFrame() {
        initComponents();
    }

    public BookingFrame(String uID) {
        this.userID = uID;
        initComponents();
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblTitle = new javax.swing.JLabel();
        lblCentre = new javax.swing.JLabel();
        txtCentre = new javax.swing.JTextField();
        lblDate = new javax.swing.JLabel();
        txtDate = new javax.swing.JTextField();
        lblTime = new javax.swing.JLabel();
        txtTime = new javax.swing.JTextField();
        lblVaccine = new javax.swing.JLabel();
        cbVaccine = new javax.swing.JComboBox<>();
        btnBook = new javax.swing.JButton();
        btnBack = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Book Appointment");
        setMinimumSize(new java.awt.Dimension(450, 400));
        getContentPane().setLayout(null);

        lblTitle.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lblTitle.setText("Book Appointment");
        getContentPane().add(lblTitle);
        lblTitle.setBounds(140, 20, 180, 25);

        lblCentre.setText("Centre ID (e.g. C01):");
        getContentPane().add(lblCentre);
        lblCentre.setBounds(40, 70, 120, 25);
        getContentPane().add(txtCentre);
        txtCentre.setBounds(170, 70, 200, 25);

        lblDate.setText("Date (dd/MM/yyyy):");
        getContentPane().add(lblDate);
        lblDate.setBounds(40, 120, 120, 25);
        getContentPane().add(txtDate);
        txtDate.setBounds(170, 120, 200, 25);

        lblTime.setText("Time (HH:mm):");
        getContentPane().add(lblTime);
        lblTime.setBounds(40, 170, 120, 25);
        getContentPane().add(txtTime);
        txtTime.setBounds(170, 170, 200, 25);

        lblVaccine.setText("Vaccine Type:");
        getContentPane().add(lblVaccine);
        lblVaccine.setBounds(40, 220, 120, 25);

        cbVaccine.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Pfizer", "Sinovac" }));
        getContentPane().add(cbVaccine);
        cbVaccine.setBounds(170, 220, 200, 25);

        btnBook.setText("Book");
        btnBook.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBookActionPerformed(evt);
            }
        });
        getContentPane().add(btnBook);
        btnBook.setBounds(170, 280, 90, 30);

        btnBack.setText("Back");
        btnBack.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBackActionPerformed(evt);
            }
        });
        getContentPane().add(btnBack);
        btnBack.setBounds(280, 280, 90, 30);

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnBookActionPerformed(java.awt.event.ActionEvent evt) {                                        
        if (ctrl.checkActiveAppointment(userID)) {
            JOptionPane.showMessageDialog(this, "You already have an active appointment.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String centre = txtCentre.getText();
        String date = txtDate.getText();
        String time = txtTime.getText();
        String vacType = cbVaccine.getSelectedItem().toString();

        String status = ctrl.processBooking(userID, centre, date, time, vacType);

        if (status.equals("E1")) {
            JOptionPane.showMessageDialog(this, "Vaccine out of stock at this location.", "Error", JOptionPane.ERROR_MESSAGE);
        } else if (status.equals("E2")) {
            JOptionPane.showMessageDialog(this, "System Error: Booking Failed.", "Error", JOptionPane.ERROR_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this, "Appointment Confirmed! ID: " + status, "Success", JOptionPane.INFORMATION_MESSAGE);
            new CitizenDashboardFrame(userID).setVisible(true);
            this.dispose();
        }
    }                                       

    private void btnBackActionPerformed(java.awt.event.ActionEvent evt) {                                        
        new CitizenDashboardFrame(userID).setVisible(true);
        this.dispose();
    }                                       

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBack;
    private javax.swing.JButton btnBook;
    private javax.swing.JComboBox<String> cbVaccine;
    private javax.swing.JLabel lblCentre;
    private javax.swing.JLabel lblDate;
    private javax.swing.JLabel lblTime;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JLabel lblVaccine;
    private javax.swing.JTextField txtCentre;
    private javax.swing.JTextField txtDate;
    private javax.swing.JTextField txtTime;
    // End of variables declaration//GEN-END:variables
}