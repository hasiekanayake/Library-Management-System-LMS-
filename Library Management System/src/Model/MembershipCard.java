package Model;

import Controller.DatabaseController;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDate;

public class MembershipCard {
    
    Connection connection = DatabaseController.connect();
    
    private int cardNumber;
    private int expirationDate;
    
    MembershipCard(){
        String sql = "SELECT `memberId` FROM `member` ORDER BY `memberId` DESC LIMIT 1"  ;
        try{
            PreparedStatement statement = connection.prepareStatement(sql);
            ResultSet rs = statement.executeQuery();
            
            if(rs.next()){
                cardNumber = rs.getInt("memberId")+ 10001;
            }
            
            
        }catch(Exception e){
            
        }
        expirationDate = LocalDate.now().getYear() + 2;
    }
     
    public int getCardNumber() {
        return cardNumber;
    } 

    public int getExpirationDate() {
        return expirationDate;
    }
    
}
