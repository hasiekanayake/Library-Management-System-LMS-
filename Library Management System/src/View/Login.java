package View;

import Controller.LoginController;
import View.Login;

public class Login extends javax.swing.JFrame {
    
    
    static Login login = new Login();
    LoginController lc = new LoginController();

    public Login() {
        initComponents();
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanelLogin = new javax.swing.JPanel();
        lblAdmin = new javax.swing.JLabel();
        lblUserName = new javax.swing.JLabel();
        txtPassword = new javax.swing.JTextField();
        lblPassword = new javax.swing.JLabel();
        txtUserName = new javax.swing.JTextField();
        btnLogin = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setLocation(new java.awt.Point(350, 150));

        jPanelLogin.setBackground(new java.awt.Color(0, 0, 51));
        jPanelLogin.setForeground(new java.awt.Color(255, 255, 255));
        jPanelLogin.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblAdmin.setFont(new java.awt.Font("Tahoma", 1, 36)); // NOI18N
        lblAdmin.setForeground(new java.awt.Color(255, 255, 255));
        lblAdmin.setText("Login");
        jPanelLogin.add(lblAdmin, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 10, -1, -1));

        lblUserName.setFont(new java.awt.Font("Trebuchet MS", 1, 24)); // NOI18N
        lblUserName.setForeground(new java.awt.Color(204, 204, 255));
        lblUserName.setText("User Name");
        jPanelLogin.add(lblUserName, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 100, -1, -1));

        txtPassword.setBackground(new java.awt.Color(204, 204, 255));
        jPanelLogin.add(txtPassword, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 170, 278, 27));

        lblPassword.setFont(new java.awt.Font("Trebuchet MS", 1, 24)); // NOI18N
        lblPassword.setForeground(new java.awt.Color(204, 204, 255));
        lblPassword.setText("Password");
        jPanelLogin.add(lblPassword, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 170, -1, -1));

        txtUserName.setBackground(new java.awt.Color(204, 204, 255));
        jPanelLogin.add(txtUserName, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 100, 278, 27));

        btnLogin.setBackground(new java.awt.Color(153, 255, 255));
        btnLogin.setFont(new java.awt.Font("Verdana", 1, 26)); // NOI18N
        btnLogin.setText("LOGIN");
        btnLogin.setBorder(javax.swing.BorderFactory.createMatteBorder(2, 2, 2, 2, new java.awt.Color(0, 255, 255)));
        btnLogin.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        btnLogin.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLoginActionPerformed(evt);
            }
        });
        jPanelLogin.add(btnLogin, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 250, 174, 39));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/View/b4.jpg"))); // NOI18N
        jPanelLogin.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 540, 353));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanelLogin, javax.swing.GroupLayout.PREFERRED_SIZE, 541, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanelLogin, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnLoginActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLoginActionPerformed
        String username = txtUserName.getText();
        String password = txtPassword.getText();

        lc.login(username, password,login);
    }//GEN-LAST:event_btnLoginActionPerformed

    public static void main(String args[]) {
        
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                login.setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnLogin;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanelLogin;
    private javax.swing.JLabel lblAdmin;
    private javax.swing.JLabel lblPassword;
    private javax.swing.JLabel lblUserName;
    private javax.swing.JTextField txtPassword;
    private javax.swing.JTextField txtUserName;
    // End of variables declaration//GEN-END:variables
}
