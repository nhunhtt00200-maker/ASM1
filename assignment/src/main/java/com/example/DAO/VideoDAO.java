package com.example.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.example.MODEL.Video;
import com.example.UTIL.DBConnector;

public class VideoDAO {
    private Connection connection;

    public VideoDAO() {
        this.connection = DBConnector.getConnection();
    }

    public boolean createVideo(Video video) {
        String sql = "INSERT INTO [video] (Id, Title, Poster, Views, Description, Active) VALUES (?, ?, ?, ?, ?, ?)";
        try {PreparedStatement stat = connection.prepareStatement(sql);
            stat.setString(1, video.getId());
            stat.setString(2, video.getTitle());
            stat.setString(3, video.getPoster());
            stat.setInt(4, video.getViews());
            stat.setString(5, video.getDescription());
            stat.setBoolean(6, video.isActive());
            int rowsInserted = stat.executeUpdate();
            return rowsInserted > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean updateVideo(Video video) {
        String sql = "UPDATE [video] SET Title = ?, Poster = ?, Views = ?, Description = ?, Active = ? WHERE Id = ?";
        try {
            PreparedStatement stat = connection.prepareStatement(sql);
            stat.setString(1, video.getTitle());
            stat.setString(2, video.getPoster());
            stat.setInt(3, video.getViews());
            stat.setString(4, video.getDescription());
            stat.setBoolean(5, video.isActive());
            stat.setString(6, video.getId());
            int rowsUpdated = stat.executeUpdate();
            return rowsUpdated > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<Video> findAll() {
        List<Video> listVideo = new ArrayList<>();
        String sql = "SELECT * FROM [video]";
        try {
            PreparedStatement stat = connection.prepareStatement(sql);
            ResultSet rs = stat.executeQuery();
            while (rs.next()) {
                Video video = new Video();
                video.setId(rs.getString("Id"));
                video.setTitle(rs.getString("Title"));
                video.setPoster(rs.getString("Poster"));
                video.setViews(rs.getInt("Views"));
                video.setDescription(rs.getString("Description"));
                video.setActive(rs.getBoolean("Active"));
                listVideo.add(video);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return listVideo;
    }

    public boolean deleteVideo(String id) {
        String sql = "DELETE FROM [video] WHERE Id = ?";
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

    public Video findById(String id) {
        String sql = "SELECT * FROM [video] WHERE Id = ?";
        try (PreparedStatement stat = connection.prepareStatement(sql)) {
            stat.setString(1, id);
            try (ResultSet rs = stat.executeQuery()) {
                if (rs.next()) {
                    Video video = new Video();
                    video.setId(rs.getString("Id"));
                    video.setTitle(rs.getString("Title"));
                    video.setPoster(rs.getString("Poster"));
                    video.setViews(rs.getInt("Views"));
                    video.setDescription(rs.getString("Description"));
                    video.setActive(rs.getBoolean("Active"));
                    return video;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
}
