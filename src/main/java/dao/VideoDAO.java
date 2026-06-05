package dao;

import entity.Video;
import model.DBConnect;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import java.util.ArrayList;
import java.util.List;

public class VideoDAO {
	public Video findById(int id){

	    String sql =

	    "SELECT * FROM videos " +

	    "WHERE id=?";

	    try(

	        Connection con =
	        DBConnect.getConnection();

	        PreparedStatement ps =
	        con.prepareStatement(sql)

	    ){

	        ps.setInt(1,id);

	        ResultSet rs =
	        ps.executeQuery();

	        if(rs.next()){

	            Video v =
	            new Video();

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

	            return v;
	        }

	    }catch(Exception e){

	        e.printStackTrace();
	    }

	    return null;
	}
	public void increaseViews(int id){

	    String sql =

	    "UPDATE videos " +

	    "SET views = views + 1 " +

	    "WHERE id=?";

	    try(

	        Connection con =
	        DBConnect.getConnection();

	        PreparedStatement ps =
	        con.prepareStatement(sql)

	    ){

	        ps.setInt(1,id);

	        ps.executeUpdate();

	    }catch(Exception e){

	        e.printStackTrace();
	    }
	}
    public List<Video> findByPage
    (
        int page,
        int pageSize
    ){

        List<Video> list =
        new ArrayList<>();

        int offset =
        (page - 1) * pageSize;

        String sql =

        "SELECT * FROM videos " +

        "ORDER BY views DESC " +

        "OFFSET ? ROWS " +

        "FETCH NEXT ? ROWS ONLY";

        try(

            Connection con =
            DBConnect.getConnection();

            PreparedStatement ps =
            con.prepareStatement(sql)

        ){

            ps.setInt(1,offset);
            ps.setInt(2,pageSize);

            ResultSet rs =
            ps.executeQuery();

            while(rs.next()){

                Video v =
                new Video();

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

    public int countVideos(){

        String sql =
        "SELECT COUNT(*) FROM videos";

        try(

            Connection con =
            DBConnect.getConnection();

            PreparedStatement ps =
            con.prepareStatement(sql)

        ){

            ResultSet rs =
            ps.executeQuery();

            if(rs.next()){

                return rs.getInt(1);
            }

        }catch(Exception e){

            e.printStackTrace();
        }

        return 0;
    }
}