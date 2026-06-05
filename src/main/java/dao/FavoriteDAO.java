package dao;

import model.DBConnect;
import entity.Video;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FavoriteDAO {

    public boolean likeVideo
    (
        int userId,
        int videoId
    ){

        String checkSql =

        "SELECT * FROM favorites " +
        "WHERE user_id=? AND video_id=?";

        try(

            Connection con =
            DBConnect.getConnection();

            PreparedStatement checkPs =
            con.prepareStatement(checkSql)

        ){

            checkPs.setInt(1,userId);
            checkPs.setInt(2,videoId);

            ResultSet rs =
            checkPs.executeQuery();

            if(rs.next()){

                return false;
            }

            String insertSql =

            "INSERT INTO favorites" +
            "(user_id,video_id)" +
            " VALUES(?,?)";

            PreparedStatement insertPs =
            con.prepareStatement(insertSql);

            insertPs.setInt(1,userId);
            insertPs.setInt(2,videoId);

            return
            insertPs.executeUpdate() > 0;

        }catch(Exception e){

            e.printStackTrace();
        }

        return false;
    }

    public boolean unlikeVideo
    (
        int userId,
        int videoId
    ){

        String sql =

        "DELETE FROM favorites " +
        "WHERE user_id=? AND video_id=?";

        try(

            Connection con =
            DBConnect.getConnection();

            PreparedStatement ps =
            con.prepareStatement(sql)

        ){

            ps.setInt(1,userId);
            ps.setInt(2,videoId);

            return
            ps.executeUpdate() > 0;

        }catch(Exception e){

            e.printStackTrace();
        }

        return false;
    }

    public List<Video> getFavoriteVideos
    (
        int userId
    ){

        List<Video> list =
        new ArrayList<>();

        String sql =

        "SELECT v.* " +

        "FROM favorites f " +

        "JOIN videos v " +

        "ON f.video_id=v.id " +

        "WHERE f.user_id=?";

        try(

            Connection con =
            DBConnect.getConnection();

            PreparedStatement ps =
            con.prepareStatement(sql)

        ){

            ps.setInt(1,userId);

            ResultSet rs =
            ps.executeQuery();

            while(rs.next()){

                Video v = new Video();

                v.setId(
                rs.getInt("id"));

                v.setTitle(
                rs.getString("title"));

                v.setDescription(
                rs.getString("description"));

                v.setYoutubeId(
                rs.getString("youtube_id"));

                v.setViews(
                rs.getInt("views"));

                list.add(v);
            }

        }catch(Exception e){

            e.printStackTrace();
        }

        return list;
    }
}