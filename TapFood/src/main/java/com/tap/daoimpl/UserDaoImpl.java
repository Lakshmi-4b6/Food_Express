package com.tap.daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.tap.dao.UserDao;
import com.tap.model.User;
import com.tap.util.DBConnection;

public class UserDaoImpl implements UserDao {

    // Insert query — NO user_id here
    private static final String insert_user =
        "INSERT INTO user (user_name, user_email, user_pass, user_phoneno, user_addr, user_role) VALUES (?,?,?,?,?,?)";

    private static final String get_User_Query =
        "SELECT * FROM user WHERE user_id=?";

    private static final String update_User_Query =
        "UPDATE user SET user_pass=?, user_phoneno=?, user_addr=?, user_role=? WHERE user_id=?";

    private static final String del_user_query =
        "DELETE FROM user WHERE user_id=?";

    private static final String get_all_users =
        "SELECT * FROM user";


    // -------------------- ADD USER --------------------
    @Override
    public void addUser(User user) {

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement stmt = connection.prepareStatement(insert_user, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, user.getUserName());
            stmt.setString(2, user.getEmail());
            stmt.setString(3, user.getPassword());
            stmt.setString(4, user.getPhone());
            stmt.setString(5, user.getAddress());
            stmt.setString(6, user.getRole());

            int res = stmt.executeUpdate();
            System.out.println("Inserted: " + res);

            // Auto-generated user_id
            ResultSet rs = stmt.getGeneratedKeys();
            if (rs.next()) {
                int newId = rs.getInt(1);
                user.setUserId(newId);
                System.out.println("Generated User ID = " + newId);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }



    // -------------------- GET USER BY ID --------------------
    @Override
    public User getUser(int userId) {

        User user = null;

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement pstmt = connection.prepareStatement(get_User_Query)) {

            pstmt.setInt(1, userId);

            ResultSet resultset = pstmt.executeQuery();

            if (resultset.next()) {
                user = extractUser(resultset);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return user;
    }



    // -------------------- UPDATE USER --------------------
    @Override
    public void updateUser(User user) {

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement pstmt = connection.prepareStatement(update_User_Query)) {

            pstmt.setString(1, user.getPassword());
            pstmt.setString(2, user.getPhone());
            pstmt.setString(3, user.getAddress());
            pstmt.setString(4, user.getRole());
            pstmt.setInt(5, user.getUserId());

            pstmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }



    // -------------------- DELETE USER --------------------
    @Override
    public void deleteUser(int userId) {

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement pstmt = connection.prepareStatement(del_user_query)) {

            pstmt.setInt(1, userId);
            pstmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }



    // -------------------- GET ALL USERS --------------------
    @Override
    public List<User> getAllUsers() {

        ArrayList<User> usersList = new ArrayList<>();

        try (Connection connection = DBConnection.getConnection();
             Statement stmt = connection.createStatement()) {

            ResultSet resultset = stmt.executeQuery(get_all_users);

            while (resultset.next()) {
                User user = extractUser(resultset);
                usersList.add(user);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return usersList;
    }



    // -------------------- EXTRACT USER FROM RESULTSET --------------------
    private User extractUser(ResultSet resultset) throws SQLException {

        int userId = resultset.getInt("user_id");
        String username = resultset.getString("user_name");
        String email = resultset.getString("user_email");
        String password = resultset.getString("user_pass");
        String phone = resultset.getString("user_phoneno");
        String address = resultset.getString("user_addr");
        String role = resultset.getString("user_role");

        // Use the constructor WITH userId
        User user = new User();
        user.setUserId(userId);
        user.setUserName(username);
        user.setEmail(email);
        user.setPassword(password);
        user.setPhone(phone);
        user.setAddress(address);
        user.setRole(role);

        return user;
    }



    @Override
    public User validateUser(String email, String password) {
        return null;
    }

}
