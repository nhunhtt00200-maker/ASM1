package com.example.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.example.MODEL.Favorite;
import com.example.UTIL.DBConnector;

public class FavoriteDAO {
    private Connection connection;

    public FavoriteDAO() {
        this.connection = DBConnector.getConnection();
    }

    public boolean createFavorite(Favorite favorite) {
        String sql = "INSERT INTO [favorite] (UserId, VideoId, LikeDate) VALUES (?, ?, ?)";
        try {PreparedStatement stat = connection.prepareStatement(sql);
            stat.setString(1, favorite.getUserId());
            stat.setString(2, favorite.getVideoId());
            stat.setString(3, favorite.getLikeDate());
            int rowsInserted = stat.executeUpdate();
            return rowsInserted > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<Favorite> findAll() {
        List<Favorite> listFavorites = new ArrayList<>();
        String sql = "SELECT * FROM [favorite]";
        try {
            PreparedStatement stat = connection.prepareStatement(sql);
            ResultSet rs = stat.executeQuery();
            while (rs.next()) {
                Favorite favorite = new Favorite();
                favorite.setId(rs.getLong("Id"));
                favorite.setUserId(rs.getString("UserId"));
                favorite.setVideoId(rs.getString("VideoId"));
                favorite.setLikeDate(rs.getString("LikeDate"));
                listFavorites.add(favorite);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return listFavorites;
    }

    public boolean deleteFavorite(long id) {
        String sql = "DELETE FROM [favorite] WHERE Id = ?";
        try {
            PreparedStatement stat = connection.prepareStatement(sql);
            stat.setLong(1, id);
            int rowsDeleted = stat.executeUpdate();
            return rowsDeleted > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean deleteByUserIdAndVideoId(String userId, String videoId) {
        String sql = "DELETE FROM [favorite] WHERE UserId = ? AND VideoId = ?";
        try (PreparedStatement stat = connection.prepareStatement(sql)) {
            stat.setString(1, userId);
            stat.setString(2, videoId);
            return stat.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
