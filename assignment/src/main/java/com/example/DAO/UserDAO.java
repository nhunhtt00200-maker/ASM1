package com.example.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.example.MODEL.User;
import com.example.UTIL.DBConnector;

public class UserDAO {
    private Connection connection;

    public UserDAO() {
        this.connection = DBConnector.getConnection();
    }

    public boolean createUser(User user) {
        String sql = "INSERT INTO [user] (Id, Password, Email, Fullname, Admin) VALUES (?, ?, ?, ?, ?)";
        try {PreparedStatement stat = connection.prepareStatement(sql);
            stat.setString(1, user.getId());
            stat.setString(2, user.getPassword());
            stat.setString(3, user.getEmail());
            stat.setString(4, user.getFullname());
            stat.setBoolean(5, user.isAdmin());
            int rowsInserted = stat.executeUpdate();
            return rowsInserted > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean updateUser(User user) {
        String sql = "UPDATE [user] SET Password = ?, Email = ?, Fullname = ?, Admin = ? WHERE Id = ?";
        try {
            PreparedStatement stat = connection.prepareStatement(sql);
            stat.setString(1, user.getPassword());
            stat.setString(2, user.getEmail());
            stat.setString(3, user.getFullname());
            stat.setBoolean(4, user.isAdmin());
            stat.setString(5, user.getId());
            
            int rowsUpdated = stat.executeUpdate();
            return rowsUpdated > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<User> findAll() {
        List<User> listUser = new ArrayList<>();
        String sql = "SELECT * FROM [user]";
        try {
            PreparedStatement stat = connection.prepareStatement(sql);
            ResultSet rs = stat.executeQuery();
            while (rs.next()) {
                User user = new User();
                user.setId(rs.getString("Id"));
                user.setPassword(rs.getString("Password"));
                user.setEmail(rs.getString("Email"));
                user.setFullname(rs.getString("Fullname"));
                user.setAdmin(rs.getBoolean("Admin"));
                listUser.add(user);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return listUser;
    }

    public boolean deleteUser(String id) {
        String sql = "DELETE FROM [user] WHERE Id = ?";
        try {
            PreparedStatement stat = connection.prepareStatement(sql);
            stat.setString(1, id);
            int rowsDeleted = stat.executeUpdate();
            return rowsDeleted > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public User findById(String id) {
        String sql = "SELECT * FROM [user] WHERE Id = ?";
        try (PreparedStatement stat = connection.prepareStatement(sql)) {
            stat.setString(1, id);
            try (ResultSet rs = stat.executeQuery()) {
                if (rs.next()) {
                    User user = new User();
                    user.setId(rs.getString("Id"));
                    user.setPassword(rs.getString("Password"));
                    user.setEmail(rs.getString("Email"));
                    user.setFullname(rs.getString("Fullname"));
                    user.setAdmin(rs.getBoolean("Admin"));
                    return user;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
}
