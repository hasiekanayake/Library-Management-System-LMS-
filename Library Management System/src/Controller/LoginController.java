package Controller;

import View.Admin;
import View.Login;
import View.Member;
import java.sql.*;
import java.sql.SQLException;

public class LoginController {

    Connection connection = DatabaseController.connect();

    public void login(String username, String password, Login login) {
        String sql = "SELECT * FROM `member` WHERE `memberName`=? AND `password`= ?";
        try {
            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setString(1, username);
            statement.setString(2, password);
            ResultSet rs = statement.executeQuery();

            if (rs.next()) {
                if ("Admin".equals(rs.getString("type"))) {
                    new Admin().setVisible(true);
                    login.dispose();
                } else {
                    new Member().setVisible(true);
                    login.dispose();
                }
            }

        } catch (SQLException e) {
            
        }

    }
   

}
