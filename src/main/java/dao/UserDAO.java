package dao;

import entity.User;
import model.DBConnect;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UserDAO {

    public User login(String email,String password){

        String sql =

        "SELECT * FROM users " +
        "WHERE email=? AND password=?";

        try(

            Connection con =
            DBConnect.getConnection();

            PreparedStatement ps =
            con.prepareStatement(sql)

        ){

            ps.setString(1,email);
            ps.setString(2,password);

            ResultSet rs =
            ps.executeQuery();

            if(rs.next()){

                User u = new User();

                u.setId(
                rs.getInt("id"));

                u.setEmail(
                rs.getString("email"));

                u.setFullname(
                rs.getString("fullname"));

                u.setAdmin(
                rs.getBoolean("admin"));

                return u;
            }

        }catch(Exception e){

            e.printStackTrace();
        }

        return null;
    }

    public boolean register(User u){

        String sql =

        "INSERT INTO users" +
        "(fullname,email,password)" +
        " VALUES(?,?,?)";

        try(

            Connection con =
            DBConnect.getConnection();

            PreparedStatement ps =
            con.prepareStatement(sql)

        ){

            ps.setString(1,
            u.getFullname());

            ps.setString(2,
            u.getEmail());

            ps.setString(3,
            u.getPassword());

            return
            ps.executeUpdate() > 0;

        }catch(Exception e){

            e.printStackTrace();
        }

        return false;
    }
}