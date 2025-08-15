package View;

import Model.Book;
import Model.Member;
import Controller.MemberController;
import Controller.BookController;

public class Admin extends javax.swing.JFrame {

    MemberController memc = new MemberController();
    BookController bc = new BookController();

    String data[] = new String[4];
    String dataM[] = new String[6];

    public Admin() {
        initComponents();
        jPanelMember.setVisible(false);
        jPanelBook.setVisible(false);
        bc.onTableBook(jTableBook);
        memc.onTableMember(jTableMember);

    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanelAdmin = new javax.swing.JPanel();
        lblLMS = new javax.swing.JLabel();
        jPanelMenu = new javax.swing.JPanel();
        btnMember = new javax.swing.JButton();
        btnBook = new javax.swing.JButton();
        btnLogOut = new javax.swing.JButton();
        jPanelImg = new javax.swing.JPanel();
        jPanelMember = new javax.swing.JPanel();
        lblMember = new javax.swing.JLabel();
        jPanelMemberInfo = new javax.swing.JPanel();
        lblMemberName = new javax.swing.JLabel();
        lblContactNo = new javax.swing.JLabel();
        txtMemberName = new javax.swing.JTextField();
        txtContactNo = new javax.swing.JTextField();
        btnAddMember = new javax.swing.JButton();
        btnUpdateMember = new javax.swing.JButton();
        btnDeleteMember = new javax.swing.JButton();
        jComType = new javax.swing.JComboBox<>();
        lblMemberType = new javax.swing.JLabel();
        txtSearchMember = new javax.swing.JTextField();
        jScrollPaneMember = new javax.swing.JScrollPane();
        jTableMember = new javax.swing.JTable();
        lblMemberImg = new javax.swing.JLabel();
        btnTotalMember = new javax.swing.JButton();
        txtTotalMember = new javax.swing.JTextField();
        jPanelBook = new javax.swing.JPanel();
        lblBook = new javax.swing.JLabel();
        jPanelBookInfo = new javax.swing.JPanel();
        lblBoolTitle = new javax.swing.JLabel();
        lblAuthor = new javax.swing.JLabel();
        txtBookTitle = new javax.swing.JTextField();
        btnAddBook = new javax.swing.JButton();
        btnUpdateBook = new javax.swing.JButton();
        btnDeleteBook = new javax.swing.JButton();
        txtAuthor = new javax.swing.JTextField();
        txtYearPublished = new javax.swing.JTextField();
        lblYearPublished = new javax.swing.JLabel();
        txtSearchBookAuthor = new javax.swing.JTextField();
        lblMemberImg1 = new javax.swing.JLabel();
        btnTotalBook = new javax.swing.JButton();
        txtTotalBook = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTableBook = new javax.swing.JTable();
        lbImgl = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setLocation(new java.awt.Point(30, 0));
        setName("Jframe"); // NOI18N

        jPanelAdmin.setBackground(new java.awt.Color(0, 0, 0));
        jPanelAdmin.setForeground(new java.awt.Color(255, 255, 255));

        lblLMS.setFont(new java.awt.Font("Bell MT", 1, 38)); // NOI18N
        lblLMS.setForeground(new java.awt.Color(255, 255, 255));
        lblLMS.setText("Library Management System");

        jPanelMenu.setBackground(new java.awt.Color(0, 0, 102));
        jPanelMenu.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        btnMember.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        btnMember.setText("Member");
        btnMember.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED, java.awt.Color.red, java.awt.Color.red, java.awt.Color.red, java.awt.Color.red));
        btnMember.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnMemberActionPerformed(evt);
            }
        });

        btnBook.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        btnBook.setText("Book");
        btnBook.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED, java.awt.Color.red, java.awt.Color.red, java.awt.Color.red, java.awt.Color.red));
        btnBook.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBookActionPerformed(evt);
            }
        });

        btnLogOut.setBackground(new java.awt.Color(255, 255, 51));
        btnLogOut.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        btnLogOut.setText("LOGOUT");
        btnLogOut.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED, new java.awt.Color(51, 51, 51), new java.awt.Color(51, 51, 51), new java.awt.Color(51, 51, 51), new java.awt.Color(51, 51, 51)));
        btnLogOut.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLogOutActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanelMenuLayout = new javax.swing.GroupLayout(jPanelMenu);
        jPanelMenu.setLayout(jPanelMenuLayout);
        jPanelMenuLayout.setHorizontalGroup(
            jPanelMenuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelMenuLayout.createSequentialGroup()
                .addGroup(jPanelMenuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanelMenuLayout.createSequentialGroup()
                        .addGap(31, 31, 31)
                        .addGroup(jPanelMenuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(btnBook, javax.swing.GroupLayout.PREFERRED_SIZE, 141, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnMember, javax.swing.GroupLayout.PREFERRED_SIZE, 141, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanelMenuLayout.createSequentialGroup()
                        .addGap(55, 55, 55)
                        .addComponent(btnLogOut, javax.swing.GroupLayout.PREFERRED_SIZE, 96, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(36, Short.MAX_VALUE))
        );
        jPanelMenuLayout.setVerticalGroup(
            jPanelMenuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelMenuLayout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addComponent(btnMember, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(37, 37, 37)
                .addComponent(btnBook, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnLogOut)
                .addGap(74, 74, 74))
        );

        jPanelImg.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanelMember.setPreferredSize(new java.awt.Dimension(759, 439));
        jPanelMember.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblMember.setFont(new java.awt.Font("Yu Gothic", 1, 24)); // NOI18N
        lblMember.setText("MEMBER");
        jPanelMember.add(lblMember, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 11, 124, 26));

        jPanelMemberInfo.setBackground(new java.awt.Color(204, 255, 204));
        jPanelMemberInfo.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        lblMemberName.setFont(new java.awt.Font("Verdana", 1, 16)); // NOI18N
        lblMemberName.setText("Member Name");

        lblContactNo.setFont(new java.awt.Font("Verdana", 1, 16)); // NOI18N
        lblContactNo.setText("Contact No");

        btnAddMember.setBackground(new java.awt.Color(102, 0, 0));
        btnAddMember.setFont(new java.awt.Font("Arial", 1, 17)); // NOI18N
        btnAddMember.setForeground(new java.awt.Color(255, 255, 255));
        btnAddMember.setText("ADD");
        btnAddMember.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 0, 0), 2));
        btnAddMember.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAddMemberActionPerformed(evt);
            }
        });

        btnUpdateMember.setBackground(new java.awt.Color(102, 0, 0));
        btnUpdateMember.setFont(new java.awt.Font("Arial", 1, 17)); // NOI18N
        btnUpdateMember.setForeground(new java.awt.Color(255, 255, 255));
        btnUpdateMember.setText("UPDATE");
        btnUpdateMember.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 0, 0), 2));
        btnUpdateMember.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnUpdateMemberActionPerformed(evt);
            }
        });

        btnDeleteMember.setBackground(new java.awt.Color(102, 0, 0));
        btnDeleteMember.setFont(new java.awt.Font("Arial", 1, 17)); // NOI18N
        btnDeleteMember.setForeground(new java.awt.Color(255, 255, 255));
        btnDeleteMember.setText("DELETE");
        btnDeleteMember.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 0, 0), 2));
        btnDeleteMember.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDeleteMemberActionPerformed(evt);
            }
        });

        jComType.setBackground(new java.awt.Color(153, 153, 255));
        jComType.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        jComType.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Member", "Admin" }));

        lblMemberType.setFont(new java.awt.Font("Verdana", 1, 16)); // NOI18N
        lblMemberType.setText("Member Type");

        javax.swing.GroupLayout jPanelMemberInfoLayout = new javax.swing.GroupLayout(jPanelMemberInfo);
        jPanelMemberInfo.setLayout(jPanelMemberInfoLayout);
        jPanelMemberInfoLayout.setHorizontalGroup(
            jPanelMemberInfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelMemberInfoLayout.createSequentialGroup()
                .addGroup(jPanelMemberInfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanelMemberInfoLayout.createSequentialGroup()
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(jPanelMemberInfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(txtMemberName, javax.swing.GroupLayout.DEFAULT_SIZE, 233, Short.MAX_VALUE)
                            .addComponent(txtContactNo)))
                    .addGroup(jPanelMemberInfoLayout.createSequentialGroup()
                        .addGroup(jPanelMemberInfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanelMemberInfoLayout.createSequentialGroup()
                                .addGap(31, 31, 31)
                                .addGroup(jPanelMemberInfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(lblMemberName)
                                    .addComponent(lblContactNo)
                                    .addComponent(lblMemberType)))
                            .addGroup(jPanelMemberInfoLayout.createSequentialGroup()
                                .addGap(47, 47, 47)
                                .addComponent(btnAddMember, javax.swing.GroupLayout.PREFERRED_SIZE, 82, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGroup(jPanelMemberInfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanelMemberInfoLayout.createSequentialGroup()
                                .addGap(16, 16, 16)
                                .addComponent(btnUpdateMember, javax.swing.GroupLayout.PREFERRED_SIZE, 106, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(43, 43, 43)
                                .addComponent(btnDeleteMember, javax.swing.GroupLayout.PREFERRED_SIZE, 106, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanelMemberInfoLayout.createSequentialGroup()
                                .addGap(38, 38, 38)
                                .addComponent(jComType, javax.swing.GroupLayout.PREFERRED_SIZE, 129, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                .addContainerGap(48, Short.MAX_VALUE))
        );
        jPanelMemberInfoLayout.setVerticalGroup(
            jPanelMemberInfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelMemberInfoLayout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addGroup(jPanelMemberInfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblMemberName)
                    .addComponent(txtMemberName, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanelMemberInfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblContactNo)
                    .addComponent(txtContactNo, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanelMemberInfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblMemberType)
                    .addComponent(jComType, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(30, 30, 30)
                .addGroup(jPanelMemberInfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnUpdateMember)
                    .addComponent(btnDeleteMember)
                    .addComponent(btnAddMember))
                .addContainerGap(25, Short.MAX_VALUE))
        );

        jPanelMember.add(jPanelMemberInfo, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 49, 480, 220));

        txtSearchMember.setBackground(new java.awt.Color(51, 51, 51));
        txtSearchMember.setFont(new java.awt.Font("Vrinda", 0, 14)); // NOI18N
        txtSearchMember.setForeground(new java.awt.Color(255, 255, 255));
        txtSearchMember.setText("Search Member");
        txtSearchMember.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtSearchMemberKeyReleased(evt);
            }
        });
        jPanelMember.add(txtSearchMember, new org.netbeans.lib.awtextra.AbsoluteConstraints(530, 20, 272, -1));

        jTableMember.setBackground(new java.awt.Color(204, 204, 255));
        jTableMember.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        jTableMember.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "Member ID", "Member Name", "Contact No", "Type", "cardNo", "ExpireDate"
            }
        ));
        jTableMember.setSelectionBackground(new java.awt.Color(51, 0, 0));
        jTableMember.setSelectionForeground(new java.awt.Color(255, 255, 204));
        jTableMember.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTableMemberMouseClicked(evt);
            }
        });
        jScrollPaneMember.setViewportView(jTableMember);

        jPanelMember.add(jScrollPaneMember, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 360, 530, 110));

        lblMemberImg.setIcon(new javax.swing.ImageIcon(getClass().getResource("/View/b6.jpg"))); // NOI18N
        jPanelMember.add(lblMemberImg, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 80, -1, 170));

        btnTotalMember.setBackground(new java.awt.Color(0, 102, 51));
        btnTotalMember.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        btnTotalMember.setForeground(new java.awt.Color(255, 255, 255));
        btnTotalMember.setText("Total Members");
        btnTotalMember.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED, new java.awt.Color(0, 102, 0), new java.awt.Color(0, 102, 0), new java.awt.Color(0, 102, 0), new java.awt.Color(0, 102, 0)));
        btnTotalMember.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTotalMemberActionPerformed(evt);
            }
        });
        jPanelMember.add(btnTotalMember, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 300, 180, 30));

        txtTotalMember.setFont(new java.awt.Font("Tahoma", 1, 24)); // NOI18N
        txtTotalMember.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        txtTotalMember.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jPanelMember.add(txtTotalMember, new org.netbeans.lib.awtextra.AbsoluteConstraints(560, 300, 150, 30));

        jPanelImg.add(jPanelMember, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 30, 820, 500));

        lblBook.setFont(new java.awt.Font("Yu Gothic", 1, 24)); // NOI18N
        lblBook.setText("BOOK");

        jPanelBookInfo.setBackground(new java.awt.Color(204, 255, 204));
        jPanelBookInfo.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        lblBoolTitle.setFont(new java.awt.Font("Verdana", 1, 16)); // NOI18N
        lblBoolTitle.setText("Book Title");

        lblAuthor.setFont(new java.awt.Font("Verdana", 1, 16)); // NOI18N
        lblAuthor.setText("Author");

        btnAddBook.setBackground(new java.awt.Color(102, 0, 0));
        btnAddBook.setFont(new java.awt.Font("Arial", 1, 17)); // NOI18N
        btnAddBook.setForeground(new java.awt.Color(255, 255, 255));
        btnAddBook.setText("ADD");
        btnAddBook.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 0, 0), 2));
        btnAddBook.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAddBookActionPerformed(evt);
            }
        });

        btnUpdateBook.setBackground(new java.awt.Color(102, 0, 0));
        btnUpdateBook.setFont(new java.awt.Font("Arial", 1, 17)); // NOI18N
        btnUpdateBook.setForeground(new java.awt.Color(255, 255, 255));
        btnUpdateBook.setText("UPDATE");
        btnUpdateBook.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 0, 0), 2));
        btnUpdateBook.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnUpdateBookActionPerformed(evt);
            }
        });

        btnDeleteBook.setBackground(new java.awt.Color(102, 0, 0));
        btnDeleteBook.setFont(new java.awt.Font("Arial", 1, 17)); // NOI18N
        btnDeleteBook.setForeground(new java.awt.Color(255, 255, 255));
        btnDeleteBook.setText("DELETE");
        btnDeleteBook.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 0, 0), 2));
        btnDeleteBook.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDeleteBookActionPerformed(evt);
            }
        });

        lblYearPublished.setFont(new java.awt.Font("Verdana", 1, 16)); // NOI18N
        lblYearPublished.setText("Year Published");

        javax.swing.GroupLayout jPanelBookInfoLayout = new javax.swing.GroupLayout(jPanelBookInfo);
        jPanelBookInfo.setLayout(jPanelBookInfoLayout);
        jPanelBookInfoLayout.setHorizontalGroup(
            jPanelBookInfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelBookInfoLayout.createSequentialGroup()
                .addGroup(jPanelBookInfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanelBookInfoLayout.createSequentialGroup()
                        .addGap(22, 22, 22)
                        .addGroup(jPanelBookInfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblAuthor, javax.swing.GroupLayout.PREFERRED_SIZE, 97, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblYearPublished)
                            .addComponent(lblBoolTitle)))
                    .addGroup(jPanelBookInfoLayout.createSequentialGroup()
                        .addGap(59, 59, 59)
                        .addComponent(btnAddBook, javax.swing.GroupLayout.PREFERRED_SIZE, 84, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGroup(jPanelBookInfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanelBookInfoLayout.createSequentialGroup()
                        .addGap(49, 49, 49)
                        .addGroup(jPanelBookInfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtYearPublished, javax.swing.GroupLayout.PREFERRED_SIZE, 233, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanelBookInfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(txtBookTitle, javax.swing.GroupLayout.DEFAULT_SIZE, 233, Short.MAX_VALUE)
                                .addComponent(txtAuthor, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 233, Short.MAX_VALUE))))
                    .addGroup(jPanelBookInfoLayout.createSequentialGroup()
                        .addGap(34, 34, 34)
                        .addComponent(btnUpdateBook, javax.swing.GroupLayout.PREFERRED_SIZE, 106, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(44, 44, 44)
                        .addComponent(btnDeleteBook, javax.swing.GroupLayout.PREFERRED_SIZE, 106, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(52, Short.MAX_VALUE))
        );
        jPanelBookInfoLayout.setVerticalGroup(
            jPanelBookInfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelBookInfoLayout.createSequentialGroup()
                .addContainerGap(21, Short.MAX_VALUE)
                .addGroup(jPanelBookInfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtBookTitle, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblBoolTitle))
                .addGap(16, 16, 16)
                .addGroup(jPanelBookInfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtAuthor, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblAuthor))
                .addGap(13, 13, 13)
                .addGroup(jPanelBookInfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtYearPublished, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblYearPublished))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 29, Short.MAX_VALUE)
                .addGroup(jPanelBookInfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnUpdateBook)
                    .addComponent(btnAddBook)
                    .addComponent(btnDeleteBook))
                .addContainerGap())
        );

        txtSearchBookAuthor.setBackground(new java.awt.Color(51, 51, 51));
        txtSearchBookAuthor.setFont(new java.awt.Font("Vrinda", 0, 14)); // NOI18N
        txtSearchBookAuthor.setForeground(new java.awt.Color(255, 255, 255));
        txtSearchBookAuthor.setText("Search Book or Author");
        txtSearchBookAuthor.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtSearchBookAuthorKeyReleased(evt);
            }
        });

        lblMemberImg1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/View/b11.jpg"))); // NOI18N

        btnTotalBook.setBackground(new java.awt.Color(0, 102, 51));
        btnTotalBook.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        btnTotalBook.setForeground(new java.awt.Color(255, 255, 255));
        btnTotalBook.setText("Total Books");
        btnTotalBook.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED, new java.awt.Color(0, 102, 0), new java.awt.Color(0, 102, 0), new java.awt.Color(0, 102, 0), new java.awt.Color(0, 102, 0)));
        btnTotalBook.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTotalBookActionPerformed(evt);
            }
        });

        txtTotalBook.setFont(new java.awt.Font("Tahoma", 1, 24)); // NOI18N
        txtTotalBook.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        txtTotalBook.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jTableBook.setBackground(new java.awt.Color(204, 204, 255));
        jTableBook.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        jTableBook.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Book ID", "Book Title", "Author", "Published Year"
            }
        ));
        jTableBook.setSelectionBackground(new java.awt.Color(51, 0, 0));
        jTableBook.setSelectionForeground(new java.awt.Color(255, 255, 204));
        jTableBook.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTableBookMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(jTableBook);

        javax.swing.GroupLayout jPanelBookLayout = new javax.swing.GroupLayout(jPanelBook);
        jPanelBook.setLayout(jPanelBookLayout);
        jPanelBookLayout.setHorizontalGroup(
            jPanelBookLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelBookLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanelBookLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanelBookLayout.createSequentialGroup()
                        .addComponent(jPanelBookInfo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(lblMemberImg1)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(jPanelBookLayout.createSequentialGroup()
                        .addComponent(lblBook, javax.swing.GroupLayout.PREFERRED_SIZE, 124, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(txtSearchBookAuthor, javax.swing.GroupLayout.PREFERRED_SIZE, 272, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(9, 10, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanelBookLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnTotalBook, javax.swing.GroupLayout.PREFERRED_SIZE, 137, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(26, 26, 26)
                .addComponent(txtTotalBook, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(100, 100, 100))
            .addGroup(jPanelBookLayout.createSequentialGroup()
                .addGap(140, 140, 140)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 518, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanelBookLayout.setVerticalGroup(
            jPanelBookLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelBookLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanelBookLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblBook, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtSearchBookAuthor, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(12, 12, 12)
                .addGroup(jPanelBookLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanelBookInfo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanelBookLayout.createSequentialGroup()
                        .addGap(32, 32, 32)
                        .addComponent(lblMemberImg1)))
                .addGap(29, 29, 29)
                .addGroup(jPanelBookLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnTotalBook)
                    .addComponent(txtTotalBook, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 31, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(21, 21, 21))
        );

        jPanelImg.add(jPanelBook, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 30, -1, 500));

        lbImgl.setIcon(new javax.swing.ImageIcon(getClass().getResource("/View/b2.jpg"))); // NOI18N
        jPanelImg.add(lbImgl, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 980, 630));

        javax.swing.GroupLayout jPanelAdminLayout = new javax.swing.GroupLayout(jPanelAdmin);
        jPanelAdmin.setLayout(jPanelAdminLayout);
        jPanelAdminLayout.setHorizontalGroup(
            jPanelAdminLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lblLMS, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(jPanelAdminLayout.createSequentialGroup()
                .addComponent(jPanelMenu, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanelImg, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        jPanelAdminLayout.setVerticalGroup(
            jPanelAdminLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelAdminLayout.createSequentialGroup()
                .addComponent(lblLMS, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(jPanelAdminLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanelMenu, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanelImg, javax.swing.GroupLayout.DEFAULT_SIZE, 631, Short.MAX_VALUE)))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanelAdmin, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanelAdmin, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnTotalBookActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTotalBookActionPerformed
        bc.totalBook(txtTotalBook);
    }//GEN-LAST:event_btnTotalBookActionPerformed

    private void btnDeleteBookActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteBookActionPerformed
        bc.deleteBook(data);
        bc.onTableBook(jTableBook);
    }//GEN-LAST:event_btnDeleteBookActionPerformed

    private void btnUpdateBookActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUpdateBookActionPerformed

        String bookTitle = txtBookTitle.getText();
        String author = txtAuthor.getText();
        String yearPublished = txtYearPublished.getText();
        Book b = new Book(bookTitle, author, yearPublished);
        bc.updateBook(b, data);
        bc.onTableBook(jTableBook);
    }//GEN-LAST:event_btnUpdateBookActionPerformed

    private void btnAddBookActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddBookActionPerformed

        String bookTitle = txtBookTitle.getText();
        String author = txtAuthor.getText();
        String yearPublished = txtYearPublished.getText();
        Book b = new Book(bookTitle, author, yearPublished);
        bc.addBook(b);
        bc.onTableBook(jTableBook);
    }//GEN-LAST:event_btnAddBookActionPerformed

    private void btnTotalMemberActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTotalMemberActionPerformed
        memc.totalMember(txtTotalMember);
    }//GEN-LAST:event_btnTotalMemberActionPerformed

    private void btnDeleteMemberActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteMemberActionPerformed
        memc.deleteMember(dataM);
        memc.onTableMember(jTableMember);
    }//GEN-LAST:event_btnDeleteMemberActionPerformed

    private void btnUpdateMemberActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUpdateMemberActionPerformed
        String memberName = txtMemberName.getText();
        String contactNo = txtContactNo.getText();
        String type = (String) jComType.getSelectedItem();
        Member mem = new Member(memberName, contactNo, type);
        memc.updateMember(mem, dataM);
        memc.onTableMember(jTableMember);
    }//GEN-LAST:event_btnUpdateMemberActionPerformed

    private void btnAddMemberActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddMemberActionPerformed
        String memberName = txtMemberName.getText();
        String contactNo = txtContactNo.getText();
        String type = (String) jComType.getSelectedItem();
        Member mem = new Member(memberName, contactNo, type);
        memc.addMember(mem);
        memc.onTableMember(jTableMember);
    }//GEN-LAST:event_btnAddMemberActionPerformed

    private void btnLogOutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLogOutActionPerformed
        this.dispose();
    }//GEN-LAST:event_btnLogOutActionPerformed

    private void btnBookActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBookActionPerformed
        jPanelMember.setVisible(false);
        jPanelBook.setVisible(true);
    }//GEN-LAST:event_btnBookActionPerformed

    private void btnMemberActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMemberActionPerformed
        jPanelMember.setVisible(true);
        jPanelBook.setVisible(false);
    }//GEN-LAST:event_btnMemberActionPerformed

    private void jTableMemberMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTableMemberMouseClicked
        dataM = memc.getDataM(jTableMember);
        memc.setValue(dataM, txtMemberName, txtContactNo, jComType);
    }//GEN-LAST:event_jTableMemberMouseClicked

    private void jTableBookMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTableBookMouseClicked
        data = bc.getData(jTableBook);
        bc.setData(data, txtBookTitle, txtAuthor, txtYearPublished);
    }//GEN-LAST:event_jTableBookMouseClicked

    private void txtSearchBookAuthorKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtSearchBookAuthorKeyReleased
        bc.searchBook(txtSearchBookAuthor.getText(), jTableBook);
    }//GEN-LAST:event_txtSearchBookAuthorKeyReleased

    private void txtSearchMemberKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtSearchMemberKeyReleased
        memc.searchMember(txtSearchMember.getText(),jTableMember);
    }//GEN-LAST:event_txtSearchMemberKeyReleased

    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Admin().setVisible(true);
                
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAddBook;
    private javax.swing.JButton btnAddMember;
    private javax.swing.JButton btnBook;
    private javax.swing.JButton btnDeleteBook;
    private javax.swing.JButton btnDeleteMember;
    private javax.swing.JButton btnLogOut;
    private javax.swing.JButton btnMember;
    private javax.swing.JButton btnTotalBook;
    private javax.swing.JButton btnTotalMember;
    private javax.swing.JButton btnUpdateBook;
    private javax.swing.JButton btnUpdateMember;
    private javax.swing.JComboBox<String> jComType;
    private javax.swing.JPanel jPanelAdmin;
    private javax.swing.JPanel jPanelBook;
    private javax.swing.JPanel jPanelBookInfo;
    private javax.swing.JPanel jPanelImg;
    private javax.swing.JPanel jPanelMember;
    private javax.swing.JPanel jPanelMemberInfo;
    private javax.swing.JPanel jPanelMenu;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPaneMember;
    private javax.swing.JTable jTableBook;
    private javax.swing.JTable jTableMember;
    private javax.swing.JLabel lbImgl;
    private javax.swing.JLabel lblAuthor;
    private javax.swing.JLabel lblBook;
    private javax.swing.JLabel lblBoolTitle;
    private javax.swing.JLabel lblContactNo;
    private javax.swing.JLabel lblLMS;
    private javax.swing.JLabel lblMember;
    private javax.swing.JLabel lblMemberImg;
    private javax.swing.JLabel lblMemberImg1;
    private javax.swing.JLabel lblMemberName;
    private javax.swing.JLabel lblMemberType;
    private javax.swing.JLabel lblYearPublished;
    private javax.swing.JTextField txtAuthor;
    private javax.swing.JTextField txtBookTitle;
    private javax.swing.JTextField txtContactNo;
    private javax.swing.JTextField txtMemberName;
    private javax.swing.JTextField txtSearchBookAuthor;
    private javax.swing.JTextField txtSearchMember;
    private javax.swing.JTextField txtTotalBook;
    private javax.swing.JTextField txtTotalMember;
    private javax.swing.JTextField txtYearPublished;
    // End of variables declaration//GEN-END:variables

}
