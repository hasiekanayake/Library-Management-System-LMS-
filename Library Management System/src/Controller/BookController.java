package Controller;

import Model.Book;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

public class BookController {

    Connection connection = DatabaseController.connect();
    
    public void addBook(Book b){
        String query1 = "INSERT INTO `book`(`bookTitle`, `author`, `yearPublished`) VALUES (?,?,?)";
        
        try{
            PreparedStatement statement = connection.prepareStatement(query1);
            statement.setString(2, b.getTitle());
            statement.setString(3, b.getAuthor());
            statement.setString(4, b.getYearPublished());
            statement.executeUpdate();
            JOptionPane.showMessageDialog(null, "Book added successfully...!");
        }catch(Exception e){
            JOptionPane.showMessageDialog(null, "Book can't add");
        }
    }
    
    public void onTableBook(JTable btable){
        String query2 = "SELECT * FROM book where status =0;" ;
        try{
            PreparedStatement statement = connection.prepareStatement(query2);
            ResultSet rs = statement.executeQuery();
            
            DefaultTableModel model = new DefaultTableModel();
            model.addColumn("Book ID");
            model.addColumn("Book Title");
            model.addColumn("Author");
            model.addColumn("Year Published");
            
            while (rs.next()){
                Object[] row = new Object[4];
                row[0] = rs.getString("bookID");
                row[1] = rs.getString("bookTitle");
                row[2] = rs.getString("author");
                row[3] = rs.getString("yearPublished");
                model.addRow(row);
            }
            btable.setModel(model);
        }catch(Exception e){
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    public void deleteBook(String data[]){
        try{
            String query3 = "UPDATE `book` SET status=1 WHERE `bookId`= ? ;";
            PreparedStatement statement = connection.prepareStatement(query3);
            statement.setString(1, data[0]);
            statement.executeUpdate();
            JOptionPane.showMessageDialog(null, "Book deleteed successfully...!");
        }catch(Exception e){
            JOptionPane.showMessageDialog(null, "Book can't delete");
        }
    }
    public String[] getData(JTable btable){
        int rownum = btable.getSelectedRow();
        String tableData[] = new String[4];
        
        if(rownum!=-1){
            tableData[0]= btable.getValueAt(rownum, 0).toString();
            tableData[1]= btable.getValueAt(rownum, 1).toString();
            tableData[2]= btable.getValueAt(rownum, 2).toString();
            tableData[3]= btable.getValueAt(rownum, 3).toString();
        }
        return tableData;
    }
    
    
    
    
    public void setData(String data[],JTextField bookTitle,JTextField author,JTextField yearPublished){
        bookTitle.setText(data[1]);
        author.setText(data[2]);
        yearPublished.setText(data[3]);
    }
    
    public void updateBook(Book b,String valuesB[]) {
        try {
            String query4 = "UPDATE `book` SET `bookTitle`=? ,`author`=?,`yearPublished`=? WHERE `bookId`=? ;";
            PreparedStatement statement = connection.prepareStatement(query4);
            statement.setString(1, b.getTitle());
            statement.setString(2, b.getAuthor());
            statement.setString(3, b.getYearPublished());
            statement.setInt(4, Integer.parseInt(valuesB[0]));
            statement.executeUpdate();
            JOptionPane.showMessageDialog(null, "Book Updated successfully...!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    
    public void searchBook(String searchB,JTable btable){
        String query5 = "SELECT * FROM `book` WHERE `bookTitle` LIKE ? OR `author` LIKE ?;" ;
        try{
            PreparedStatement statement = connection.prepareStatement(query5);
            statement.setString(1, searchB + "%");
            statement.setString(2, searchB + "%");
            ResultSet rs = statement.executeQuery();
            
            DefaultTableModel model = new DefaultTableModel();
            model.addColumn("Book ID");
            model.addColumn("Book Title");
            model.addColumn("Author");
            model.addColumn("Year Published");
            
            while (rs.next()){
                Object[] row = new Object[4];
                row[0] = rs.getString("bookID");
                row[1] = rs.getString("bookTitle");
                row[2] = rs.getString("author");
                row[3] = rs.getString("yearPublished");
                model.addRow(row);
            }
            btable.setModel(model);
        }catch(Exception e){
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
   
    
    
    public void totalBook(JTextField totbook){
        try {
            String query6 = "SELECT Count(*) AS total FROM book where status =0;";
            
            PreparedStatement statement = connection.prepareStatement(query6);
            ResultSet rs = statement.executeQuery();
            int totalBooks = 0;
            if(rs.next()){
                totalBooks = rs.getInt("total");
            }        
            totbook.setText(String.valueOf(totalBooks));
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
       
    }
    
    public void memSearchBook(String searchB,JTable bSTable){
        String query5 = "SELECT * FROM `book` WHERE `bookTitle` LIKE ? OR `author` LIKE ?;" ;
        try{
            PreparedStatement statement = connection.prepareStatement(query5);
            statement.setString(1, searchB + "%");
            statement.setString(2, searchB + "%");
            ResultSet rs = statement.executeQuery();
            
            DefaultTableModel model = new DefaultTableModel();
            model.addColumn("Book Title");
            model.addColumn("Author");
            
            while (rs.next()){
                Object[] row = new Object[2];
                row[0] = rs.getString("bookTitle");
                row[1] = rs.getString("author");
                model.addRow(row);
            }
            bSTable.setModel(model);
        }catch(Exception e){
            JOptionPane.showMessageDialog(null, "Error " + e.getMessage());
        }
    }
}
