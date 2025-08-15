package Controller;

import Model.Member;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JComboBox;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

public class MemberController {

    Connection connection = DatabaseController.connect();

    public void addMember(Member mem) {

        try {
            String sql1 = "INSERT INTO `member`(`memberName`, `contactNo`, `cardno`, `expireDate`,`type`) VALUES (?,?,?,?,?);";
            PreparedStatement statement = connection.prepareStatement(sql1);
            statement.setString(1, mem.getMemberName());
            statement.setString(2, mem.getContactNo());
            statement.setInt(3, mem.getCardNumber());
            statement.setInt(4, mem.getExpirationDate());
            statement.setString(5, mem.getType());
            statement.executeUpdate();
            JOptionPane.showMessageDialog(null, "Member added successfully...!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Member can't added");
        }
    }

    
    
    public void onTableMember(JTable mtable) {

        String sql2 = "SELECT * FROM member where status=0 ";
        try {
            PreparedStatement statement = connection.prepareStatement(sql2);
            ResultSet rs = statement.executeQuery();

            DefaultTableModel model = new DefaultTableModel();
            model.addColumn("Member ID");
            model.addColumn("Member Name");
            model.addColumn("Contact No");
            model.addColumn("Type");
            model.addColumn("Card Number");
            model.addColumn("Expiration Date");

            while (rs.next()) {
                Object[] row = new Object[6];
                row[0] = rs.getString("memberId");
                row[1] = rs.getString("memberName");
                row[2] = rs.getString("contactNo");
                row[3] = rs.getString("type");
                row[4] = rs.getString("cardno");
                row[5] = rs.getString("expireDate");
                model.addRow(row);
            }
            mtable.setModel(model);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    

    public void deleteMember(String dataM[]) {
        try {
            String sql3 = "UPDATE `member` SET `status`= 1 WHERE `memberId`=? ;";
            PreparedStatement statement = connection.prepareStatement(sql3);
            statement.setString(1, dataM[0]);
            statement.executeUpdate();
            JOptionPane.showMessageDialog(null, "Member deleteed successfully...!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Member can't delete");
        }
    }

    public String[] getDataM(JTable mtable) {
        int rownum1 = mtable.getSelectedRow();
        String tableDataM[] = new String[6];

        if (rownum1 != -1) {
            tableDataM[0] = mtable.getValueAt(rownum1, 0).toString();
            tableDataM[1] = mtable.getValueAt(rownum1, 1).toString();
            tableDataM[2] = mtable.getValueAt(rownum1, 2).toString();
            tableDataM[3] = mtable.getValueAt(rownum1, 3).toString();
            tableDataM[4] = mtable.getValueAt(rownum1, 4).toString();
            tableDataM[5] = mtable.getValueAt(rownum1, 5).toString();
        }
        return tableDataM;
    }
    
    
    public void setValue(String value[],JTextField name,JTextField contactno,JComboBox type){
        name.setText(value[1]);
        contactno.setText(value[2]);
        if("Member".equals(value[3])){
            type.setSelectedIndex(0);
        }else{
            type.setSelectedIndex(1);
        }
    }
    
    public void updateMember(Member mem,String data[]) {
        try {
            String sql4 = "UPDATE `member` SET `memberName`=? ,`contactNo`=?,`type`=? WHERE `memberId`=? ;";
            PreparedStatement statement = connection.prepareStatement(sql4);
            statement.setString(1, mem.getMemberName());
            statement.setString(2, mem.getContactNo());
            statement.setString(3, mem.getType());
            statement.setInt(4, Integer.parseInt(data[0]));
            statement.executeUpdate();
            JOptionPane.showMessageDialog(null, "Member Updated successfully...!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    public void searchMember(String searchM,JTable mtable) {

        String sql5 = "SELECT * FROM `member` WHERE `memberId` LIKE ? OR `memberName` LIKE ?;";
        try {
            PreparedStatement statement = connection.prepareStatement(sql5);
            statement.setString(1, searchM + "%");
            statement.setString(2, searchM + "%");
            ResultSet rs = statement.executeQuery();

            DefaultTableModel model = new DefaultTableModel();
            model.addColumn("Member ID");
            model.addColumn("Member Name");
            model.addColumn("Contact No");
            model.addColumn("Type");
            model.addColumn("Card Number");
            model.addColumn("Expiration Date");

            while (rs.next()) {
                Object[] row = new Object[6];
                row[0] = rs.getString("memberId");
                row[1] = rs.getString("memberName");
                row[2] = rs.getString("contactNo");
                row[3] = rs.getString("type");
                row[4] = rs.getString("cardno");
                row[5] = rs.getString("expireDate");
                model.addRow(row);
            }
            mtable.setModel(model);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    
    public void totalMember(JTextField totmem){
        try {
            String sql6 = "SELECT Count(*) AS total FROM member where status=0;";
            
            PreparedStatement statement = connection.prepareStatement(sql6);
            ResultSet rs = statement.executeQuery();
            int totalMembers = 0;
            if(rs.next()){
                totalMembers = rs.getInt("total");
            }        
            totmem.setText(String.valueOf(totalMembers));
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
       
    }
}
