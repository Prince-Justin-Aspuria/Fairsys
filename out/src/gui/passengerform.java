/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package gui;

import fairsys1.fareCalcu;
import fairsys1.locmanager;

/**
 *
 * @author justi
 */
public class passengerform extends javax.swing.JPanel {

    /**
     * Creates new form passengerform
     */
    public passengerform() {
        initComponents();
        cmbpickup.addActionListener(e -> updateFare());
        cmbdropoff.addActionListener(e -> updateFare());
        
        // Apply transparency and custom styling to combo boxes
        hideAndStyleComboBox(cmbdropoff);
        hideAndStyleComboBox(cmbpickup);
        
        // Fix txtpassname transparency
        txtpassname.setOpaque(false);
        txtpassname.setBackground(new java.awt.Color(0, 0, 0, 0));

        String[] locations = {
            "Imus",
            "Bacoor",
            "Kawit",
            "Noveleta",
            "Rosario",
            "General Trias",
            "Tanza",
            "Naic"
        };

        for (String location : locations) {
            cmbdropoff.addItem(location);
            cmbpickup.addItem(location);
        }

        cmbdropoff.setSelectedIndex(-1);
        cmbpickup.setSelectedIndex(-1);
    }
    
    
    public String getPickUp(){
        String pickup="";
        if(cmbpickup.getSelectedItem() != null){
            pickup = cmbpickup.getSelectedItem().toString();
        }
        return pickup;
        
    }
    public String getDropOff(){
        String drop = "";
        
        if (cmbdropoff.getSelectedItem() !=null) {
            drop= cmbdropoff.getSelectedItem().toString();
        }
        
        return drop;
    }
    fareCalcu calc = new fareCalcu();
    locmanager dist = new locmanager();
    
    public int getFare(){
        int drop = cmbdropoff.getSelectedIndex();
        int pickup = cmbpickup.getSelectedIndex();
        int fare = 0;
        
        if(drop != -1&&pickup != -1&&drop!=pickup){
            double distance = dist.getDistance(pickup+1, drop+1);
            fare = calc.getfare(distance);
        }
        return fare;
    }
    
    public double getDistance(){
        int drop = cmbdropoff.getSelectedIndex();
        int pickup = cmbpickup.getSelectedIndex();
        double distance = 0;
        
        if(drop != -1&&pickup != -1&&drop!=pickup){
            distance = dist.getDistance(pickup+1, drop+1); 
        }
        return distance;
    }
    
    public void updateFare(){
        int drop = cmbdropoff.getSelectedIndex();
        int pickup = cmbpickup.getSelectedIndex();
        
        if(drop == -1||pickup == -1|| drop==pickup){
            lblTotalFare.setText("FARE: --");
            lbldistance.setText("DISTANCE: --");
        }else{
            double distance = getDistance();
            int fare = getFare();
            lbldistance.setText(
                String.format("DISTANCE: %.1f KM", distance)
            );
            lblTotalFare.setText("FARE: ₱" + fare);
        }
    }
    
    public boolean isPassengerValid() {
        if (cmbpickup.getSelectedIndex() == -1) {
            javax.swing.JOptionPane.showMessageDialog(this, "Please select a pickup location.");
            return false;
        }

        if (cmbdropoff.getSelectedIndex() == -1) {
            javax.swing.JOptionPane.showMessageDialog(this, "Please select a dropoff location.");
            return false;
        }

        if (cmbpickup.getSelectedItem().equals(cmbdropoff.getSelectedItem())) {
            javax.swing.JOptionPane.showMessageDialog(this, "Pickup and dropoff cannot be the same.");
            return false;
        }

        return true;
    }
    
    private void hideAndStyleComboBox(javax.swing.JComboBox<String> combo) {
        combo.setUI(new javax.swing.plaf.basic.BasicComboBoxUI() {
            @Override
            protected javax.swing.JButton createArrowButton() {
                javax.swing.JButton arrow = new javax.swing.JButton();
                arrow.setPreferredSize(new java.awt.Dimension(0, 0));
                arrow.setMinimumSize(new java.awt.Dimension(0, 0));
                arrow.setMaximumSize(new java.awt.Dimension(0, 0));
                arrow.setVisible(false);
                return arrow;
            }
            
            // This prevents the default white/gray background box behind the selected value
            @Override
            public void paintCurrentValueBackground(java.awt.Graphics g, java.awt.Rectangle bounds, boolean hasFocus) {
                // Do not paint default background box
            }
        });

        combo.setBorder(null);
        combo.setOpaque(false);
        combo.setBackground(new java.awt.Color(0, 0, 0, 0));

        // Style the dropdown list popup items
        combo.setRenderer(new javax.swing.DefaultListCellRenderer() {
            @Override
            public java.awt.Component getListCellRendererComponent(javax.swing.JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
                javax.swing.JLabel label = (javax.swing.JLabel) super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                label.setOpaque(true);
                if (isSelected) {
                    label.setBackground(new java.awt.Color(120, 80, 255, 150)); // Selection highlight
                    label.setForeground(java.awt.Color.WHITE);
                } else {
                    label.setBackground(java.awt.Color.WHITE); // Dropdown menu item background
                    label.setForeground(java.awt.Color.BLACK);
                }
                return label;
            }
        });
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        bgform1 = new gui.bgform();
        txtpassname = new javax.swing.JTextField();
        btnremove = new gui.trash();
        bgfromto1 = new gui.bgfromto();
        btndropoffarrow = new javax.swing.JButton();
        btnpickuparrow = new javax.swing.JButton();
        cmbpickup = new javax.swing.JComboBox<>();
        cmbdropoff = new javax.swing.JComboBox<>();
        lblTotalFare = new javax.swing.JLabel();
        lbldistance = new javax.swing.JLabel();

        setBackground(new java.awt.Color(250, 250, 250));
        setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        bgform1.setBackground(new java.awt.Color(250, 250, 250));

        txtpassname.setFont(new java.awt.Font("Verdana", 1, 24)); // NOI18N
        txtpassname.setForeground(new java.awt.Color(255, 255, 255));
        txtpassname.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        txtpassname.setText("PASSENGER");
        txtpassname.setBorder(null);
        txtpassname.addActionListener(this::txtpassnameActionPerformed);

        btnremove.setText("trash1");
        btnremove.addActionListener(this::btnremoveActionPerformed);

        btndropoffarrow.setBorder(null);
        btndropoffarrow.setContentAreaFilled(false);
        btndropoffarrow.setFocusPainted(false);
        btndropoffarrow.addActionListener(this::btndropoffarrowActionPerformed);

        btnpickuparrow.setBorder(null);
        btnpickuparrow.setContentAreaFilled(false);
        btnpickuparrow.setFocusPainted(false);
        btnpickuparrow.addActionListener(this::btnpickuparrowActionPerformed);

        cmbpickup.setFont(new java.awt.Font("Verdana", 0, 14)); // NOI18N
        cmbpickup.setBorder(null);
        cmbpickup.addActionListener(this::cmbpickupActionPerformed);

        cmbdropoff.setFont(new java.awt.Font("Verdana", 0, 14)); // NOI18N
        cmbdropoff.setBorder(null);
        cmbdropoff.addActionListener(this::cmbdropoffActionPerformed);

        javax.swing.GroupLayout bgfromto1Layout = new javax.swing.GroupLayout(bgfromto1);
        bgfromto1.setLayout(bgfromto1Layout);
        bgfromto1Layout.setHorizontalGroup(
            bgfromto1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, bgfromto1Layout.createSequentialGroup()
                .addContainerGap(79, Short.MAX_VALUE)
                .addGroup(bgfromto1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(cmbpickup, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 204, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cmbdropoff, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 204, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(bgfromto1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(btnpickuparrow, javax.swing.GroupLayout.DEFAULT_SIZE, 26, Short.MAX_VALUE)
                    .addComponent(btndropoffarrow, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(15, 15, 15))
        );
        bgfromto1Layout.setVerticalGroup(
            bgfromto1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, bgfromto1Layout.createSequentialGroup()
                .addGroup(bgfromto1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(bgfromto1Layout.createSequentialGroup()
                        .addGap(14, 14, 14)
                        .addComponent(btnpickuparrow, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(bgfromto1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(cmbpickup, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGroup(bgfromto1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(bgfromto1Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btndropoffarrow, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(14, 14, 14))
                    .addGroup(bgfromto1Layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addComponent(cmbdropoff, javax.swing.GroupLayout.DEFAULT_SIZE, 41, Short.MAX_VALUE)
                        .addContainerGap())))
        );

        lblTotalFare.setFont(new java.awt.Font("Verdana", 1, 24)); // NOI18N
        lblTotalFare.setForeground(new java.awt.Color(250, 250, 250));
        lblTotalFare.setText("TOTAL FARE:");

        lbldistance.setFont(new java.awt.Font("Verdana", 1, 24)); // NOI18N
        lbldistance.setForeground(new java.awt.Color(250, 250, 250));
        lbldistance.setText("DISTANCE: ");

        javax.swing.GroupLayout bgform1Layout = new javax.swing.GroupLayout(bgform1);
        bgform1.setLayout(bgform1Layout);
        bgform1Layout.setHorizontalGroup(
            bgform1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(bgform1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(bgform1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(bgform1Layout.createSequentialGroup()
                        .addComponent(txtpassname, javax.swing.GroupLayout.PREFERRED_SIZE, 273, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnremove, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(bgform1Layout.createSequentialGroup()
                        .addGap(0, 2, Short.MAX_VALUE)
                        .addComponent(bgfromto1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 6, Short.MAX_VALUE))
                    .addGroup(bgform1Layout.createSequentialGroup()
                        .addComponent(lbldistance, javax.swing.GroupLayout.PREFERRED_SIZE, 304, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(bgform1Layout.createSequentialGroup()
                        .addComponent(lblTotalFare, javax.swing.GroupLayout.PREFERRED_SIZE, 304, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        bgform1Layout.setVerticalGroup(
            bgform1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(bgform1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(bgform1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtpassname, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnremove, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(bgfromto1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(29, 29, 29)
                .addComponent(lbldistance)
                .addGap(29, 29, 29)
                .addComponent(lblTotalFare)
                .addContainerGap(46, Short.MAX_VALUE))
        );

        add(bgform1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 350, 340));
    }// </editor-fold>//GEN-END:initComponents
    
    public String getPassengerName() {
        String name = txtpassname.getText().trim();

        return name.isEmpty() ? "Passenger" : name;
    }
    
    private void txtpassnameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtpassnameActionPerformed
        // TODO add your handling code here:
        
    }//GEN-LAST:event_txtpassnameActionPerformed

    private void btnremoveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnremoveActionPerformed
        java.awt.Container parent = getParent();

        if (parent != null) {
            parent.remove(this);
            parent.revalidate();
            parent.repaint();
        }
    }//GEN-LAST:event_btnremoveActionPerformed

    private void cmbpickupActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbpickupActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cmbpickupActionPerformed

    private void cmbdropoffActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbdropoffActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cmbdropoffActionPerformed

    private void btndropoffarrowActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btndropoffarrowActionPerformed
        cmbdropoff.showPopup();
    }//GEN-LAST:event_btndropoffarrowActionPerformed

    private void btnpickuparrowActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnpickuparrowActionPerformed
        cmbpickup.showPopup();
    }//GEN-LAST:event_btnpickuparrowActionPerformed

    public void setPickupIndex(int index) {
        cmbpickup.setSelectedIndex(index);
    }

    public void setDropoffIndex(int index) {
        cmbdropoff.setSelectedIndex(index);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private gui.bgform bgform1;
    private gui.bgfromto bgfromto1;
    private javax.swing.JButton btndropoffarrow;
    private javax.swing.JButton btnpickuparrow;
    private gui.trash btnremove;
    private javax.swing.JComboBox<String> cmbdropoff;
    private javax.swing.JComboBox<String> cmbpickup;
    private javax.swing.JLabel lblTotalFare;
    private javax.swing.JLabel lbldistance;
    private javax.swing.JTextField txtpassname;
    // End of variables declaration//GEN-END:variables
}
