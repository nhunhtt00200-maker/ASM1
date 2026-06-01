package com.example.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.example.MODEL.Share;
import com.example.UTIL.DBConnector;

public class ShareDAO {
    private Connection connection;

    public ShareDAO() {
        this.connection = DBConnector.getConnection();
    }

    public boolean createShare(Share share) {
        String sql = "INSERT INTO [share] (UserId, VideoId, Emails, ShareDate) VALUES (?, ?, ?, ?)";
        try {PreparedStatement stat = connection.prepareStatement(sql);
            stat.setString(1, share.getUserId());
            stat.setString(2, share.getVideoId());
            stat.setString(3, share.getEmails());
            stat.setString(4, share.getShareDate());
            int rowsInserted = stat.executeUpdate();
            return rowsInserted > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public List<Share> findAll() {
        List<Share> listShares = new ArrayList<Share>();
        String sql = "SELECT * FROM [share]";
        try {
            PreparedStatement stat = connection.prepareStatement(sql);
            ResultSet rs = stat.executeQuery();
            while (rs.next()) {
                Share share = new Share();
                share.setId(rs.getLong("Id"));
                share.setUserId(rs.getString("UserId"));
                share.setVideoId(rs.getString("VideoId"));
                share.setEmails(rs.getString("Emails"));
                share.setShareDate(rs.getString("ShareDate"));
                listShares.add(share);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return listShares;
    }

}
