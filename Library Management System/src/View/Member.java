package View;

import Controller.BookController;

public class Member extends javax.swing.JFrame {

    BookController bc = new BookController();
    
    public Member() {
        initComponents();
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanelMember = new javax.swing.JPanel();
        jPanelMeemberView = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTableMemSBook = new javax.swing.JTable();
        txtMemSearchBooks = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        btnMemLogOut = new javax.swing.JButton();
        lblMember = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setLocation(new java.awt.Point(30, 0));

        jPanelMember.setPreferredSize(new java.awt.Dimension(1240, 747));
        jPanelMember.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanelMeemberView.setBackground(new java.awt.Color(0, 51, 51));

        jLabel1.setFont(new java.awt.Font("Tw Cen MT Condensed Extra Bold", 1, 36)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("MEMBER");

        jTableMemSBook.setBackground(new java.awt.Color(204, 204, 255));
        jTableMemSBook.setBorder(new javax.swing.border.MatteBorder(null));
        jTableMemSBook.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null}
            },
            new String [] {
                "Book Title", "Author"
            }
        ));
        jScrollPane1.setViewportView(jTableMemSBook);

        txtMemSearchBooks.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtMemSearchBooksActionPerformed(evt);
            }
        });
        txtMemSearchBooks.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtMemSearchBooksKeyReleased(evt);
            }
        });

        jLabel2.setFont(new java.awt.Font("Tahoma", 0, 26)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(204, 255, 204));
        jLabel2.setText("Search Books and Author");

        btnMemLogOut.setBackground(new java.awt.Color(255, 255, 51));
        btnMemLogOut.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        btnMemLogOut.setText("LOGOUT");
        btnMemLogOut.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED, new java.awt.Color(51, 51, 51), new java.awt.Color(51, 51, 51), new java.awt.Color(51, 51, 51), new java.awt.Color(51, 51, 51)));
        btnMemLogOut.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnMemLogOutActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanelMeemberViewLayout = new javax.swing.GroupLayout(jPanelMeemberView);
        jPanelMeemberView.setLayout(jPanelMeemberViewLayout);
        jPanelMeemberViewLayout.setHorizontalGroup(
            jPanelMeemberViewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelMeemberViewLayout.createSequentialGroup()
                .addGap(300, 300, 300)
                .addComponent(jLabel1)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanelMeemberViewLayout.createSequentialGroup()
                .addContainerGap(56, Short.MAX_VALUE)
                .addGroup(jPanelMeemberViewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanelMeemberViewLayout.createSequentialGroup()
                        .addComponent(jLabel2)
                        .addGap(18, 18, 18)
                        .addComponent(txtMemSearchBooks, javax.swing.GroupLayout.PREFERRED_SIZE, 282, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(63, 63, 63))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanelMeemberViewLayout.createSequentialGroup()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(112, 112, 112))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanelMeemberViewLayout.createSequentialGroup()
                        .addComponent(btnMemLogOut, javax.swing.GroupLayout.PREFERRED_SIZE, 96, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(34, 34, 34))))
        );
        jPanelMeemberViewLayout.setVerticalGroup(
            jPanelMeemberViewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelMeemberViewLayout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addComponent(jLabel1)
                .addGap(53, 53, 53)
                .addGroup(jPanelMeemberViewLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel2)
                    .addComponent(txtMemSearchBooks, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(37, 37, 37)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 188, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 40, Short.MAX_VALUE)
                .addComponent(btnMemLogOut)
                .addGap(30, 30, 30))
        );

        jPanelMember.add(jPanelMeemberView, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 120, 710, 470));

        lblMember.setIcon(new javax.swing.ImageIcon(getClass().getResource("/View/b1.jpg"))); // NOI18N
        lblMember.setPreferredSize(new java.awt.Dimension(1196, 695));
        jPanelMember.add(lblMember, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1150, -1));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanelMember, javax.swing.GroupLayout.PREFERRED_SIZE, 1150, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanelMember, javax.swing.GroupLayout.PREFERRED_SIZE, 694, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtMemSearchBooksActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtMemSearchBooksActionPerformed
        
    }//GEN-LAST:event_txtMemSearchBooksActionPerformed

    private void txtMemSearchBooksKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtMemSearchBooksKeyReleased
        bc.memSearchBook(txtMemSearchBooks.getText(), jTableMemSBook);
    }//GEN-LAST:event_txtMemSearchBooksKeyReleased

    private void btnMemLogOutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMemLogOutActionPerformed
        this.dispose();
    }//GEN-LAST:event_btnMemLogOutActionPerformed

    
    public static void main(String args[]) {
        
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Member().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnMemLogOut;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanelMeemberView;
    private javax.swing.JPanel jPanelMember;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTableMemSBook;
    private javax.swing.JLabel lblMember;
    private javax.swing.JTextField txtMemSearchBooks;
    // End of variables declaration//GEN-END:variables
}
