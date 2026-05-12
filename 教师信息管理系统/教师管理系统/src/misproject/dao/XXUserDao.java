package misproject.dao;

import misproject.pojo.XXUser;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;


/**
 * 对XXUser表的浏览、查询、添加、修改、删除操作
 */
public class XXUserDao {
    /**
     * 对XXUser表的浏览操作
     */
    public static List<XXUser> allXXUsers() {
        List<XXUser> XXUsers=new ArrayList<XXUser>();
        JDBC jdbc=new JDBC();
        try {
            jdbc.startConnection();
            String sql = "select * from jkaoqin";
            ResultSet rs=jdbc.query(sql);
            while(rs.next()) {
                XXUser XXUser=new XXUser();
                XXUser.setId(rs.getInt("id"));
                XXUser.setName(rs.getString("name"));
                XXUser.setsex(rs.getString("sex"));
                XXUser.setkaoqinxinxi(rs.getString("kaoqinxinxi"));
                XXUser.setkaoqiriqi(rs.getDate("kaoqiriqi"));
                XXUsers.add(XXUser);
            }
            rs.close();
            jdbc.stopConnection();
        } catch (Exception e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
            return null;
        }
        return XXUsers;
    }
    /**
     * 对XXUser表的查询操作，按照name值查询
     */
    public static List<XXUser> queryXXUsersByName(String name) {
        List<XXUser> XXUsers=new ArrayList<XXUser>();
        JDBC jdbc=new JDBC();
        try {
            jdbc.startConnection();
            String sql = "select * from jkaoqin where name like '%"+name+"%'";
            ResultSet rs=jdbc.query(sql);
            while(rs.next()) {
                XXUser XXUser=new XXUser();
                XXUser.setId(rs.getInt("id"));
                XXUser.setName(rs.getString("name"));
                XXUser.setsex(rs.getString("sex"));
                XXUser.setkaoqinxinxi(rs.getString("kaoqinxinxi"));
                XXUser.setkaoqiriqi(rs.getDate("kaoqiriqi"));
                XXUsers.add(XXUser);
            }
            rs.close();
            jdbc.stopConnection();
        } catch (Exception e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
            return null;
        }
        return XXUsers;
    }
    /**
     * 对XXUser表的查询操作，按照name和sex值查询
     */
    public static List<XXUser> queryXXUsersByNameAndsex(String name,String sex) {
        List<XXUser> XXUsers=new ArrayList<XXUser>();
        JDBC jdbc=new JDBC();
        try {
            jdbc.startConnection();
            String sql = "select * from jkaoqin where name like '%"+name+"%' and sex='"+sex+"'";
            ResultSet rs=jdbc.query(sql);
            while(rs.next()) {
                XXUser XXUser=new XXUser();
                XXUser.setId(rs.getInt("id"));
                XXUser.setName(rs.getString("name"));
                XXUser.setsex(rs.getString("sex"));
                XXUser.setkaoqinxinxi(rs.getString("kaoqinxinxi"));
                XXUser.setkaoqiriqi(rs.getDate("kaoqiriqi"));
                XXUsers.add(XXUser);
            }
            rs.close();
            jdbc.stopConnection();
        } catch (Exception e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
            return null;
        }
        return XXUsers;
    }
    /**
     * 对XXUser表的查询操作，按照id值查询
     */
    public static XXUser queryXXUsersById(int id) {
        JDBC jdbc=new JDBC();
        XXUser XXUser=null;
        try {
            jdbc.startConnection();
            String sql = "select * from  jkaoqin where id="+id;
            ResultSet rs=jdbc.query(sql);
            if(rs.next()) {
                XXUser=new XXUser();
                XXUser.setId(rs.getInt("id"));
                XXUser.setName(rs.getString("name"));
                XXUser.setsex(rs.getString("sex"));
                XXUser.setkaoqinxinxi(rs.getString("kaoqinxinxi"));
                XXUser.setkaoqiriqi(rs.getDate("kaoqiriqi"));
            }
            rs.close();
            jdbc.stopConnection();
        } catch (Exception e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
            return null;
        }
        return XXUser;
    }
    /**
     * 对XXUser表的添加操作
     */
    public static int insertXXUser(XXUser XXUser) {
        JDBC jdbc=new JDBC();
        int result=0;
        try {
            jdbc.startConnection();
            String sql = "insert into jkaoqin(name,sex,kaoqinxinxi,kaoqiriqi) values (?,?,?,?)";
            Connection connection=jdbc.getConnection();
            PreparedStatement pStatement=connection.prepareStatement(sql);
            pStatement.setString(1, XXUser.getName());
            pStatement.setString(2,XXUser.getsex());
            pStatement.setString(3, XXUser.getkaoqinxinxi());
            pStatement.setDate(4, XXUser.getkaoqiriqi());
            System.out.println(sql);
            result=pStatement.executeUpdate();
            jdbc.stopConnection();
        } catch (Exception e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
            return 0;
        }
        return result;
    }
    /**
     * 对XXUser表的修改操作
     */
    public static int updateXXUserkaoqinxinxi(String kaoqinxinxi,int id) {
        JDBC jdbc=new JDBC();
        int result=0;
        try {
            jdbc.startConnection();
            String sql="update jkaoqin set kaoqinxinxi='"+kaoqinxinxi+"' where id="+id;
            System.out.println(sql);
            result=jdbc.update(sql);
            jdbc.stopConnection();
        } catch (Exception e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
            return 0;
        }
        return result;
    }
    /**
     * 对XXUser表的修改操作
     */
    public static int updateXXUser(XXUser XXUser) {
        JDBC jdbc=new JDBC();
        int result=0;
        try {
            jdbc.startConnection();
            String sql="update jkaoqin set name=?,sex=?,kaoqinxinxi=?,kaoqiriqi=? where id=?";
            System.out.println(sql);
            Connection connection=jdbc.getConnection();
            PreparedStatement pStatement=connection.prepareStatement(sql);
            pStatement.setString(1, XXUser.getName());
            pStatement.setString(2,XXUser.getsex());
            pStatement.setString(3, XXUser.getkaoqinxinxi());
            pStatement.setDate(4, XXUser.getkaoqiriqi());
            pStatement.setInt(5, XXUser.getId());
            System.out.println(sql);
            result=pStatement.executeUpdate();
            jdbc.stopConnection();
        } catch (Exception e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
            return 0;
        }
        return result;
    }
    /**
     * 对XXUser表的删除操作
     */
    public static int deleteXXUserById(int id) {
        JDBC jdbc=new JDBC();
        int result=0;
        try {
            jdbc.startConnection();
            String sql="delete from jkaoqin where id="+id;
            System.out.println(sql);
            result=jdbc.update(sql);
            jdbc.stopConnection();
        } catch (Exception e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
            return 0;
        }
        return result;
    }
}
