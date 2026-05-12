package misproject.pojo;


import java.sql.Date;
import java.text.ParseException;
import java.text.SimpleDateFormat;

/**
 * 数据表user的实体类
 */
public class User {
    private int id;
    private String name;
    private String sex;
    private String kaoqin;
    private Date kaoqinriqi;
    public User() {
        super();
    }
    public User(String name, String sex, String kaoqin, Date kaoqinriqi) {
        super();
        this.name = name;
        this.sex = sex;
        this.kaoqin = kaoqin;
        this.kaoqinriqi = kaoqinriqi;
    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getSex() {
        return sex;
    }
    public void setSex(String sex) {
        this.sex = sex;
    }
    public String getkaoqin() {
        return kaoqin;
    }
    public void setkaoqin(String kaoqin) {
        this.kaoqin = kaoqin;
    }
    public Date getkaoqinriqi() {
        return kaoqinriqi;
    }
    public void setkaoqinriqi(Date kaoqinriqi) {
        this.kaoqinriqi = kaoqinriqi;
    }
    public void setkaoqinriqi(String kaoqinriqi) {
        SimpleDateFormat format=new SimpleDateFormat("yyyy-MM-dd");
        java.util.Date date;
        try {
            date = format.parse(kaoqinriqi);
            this.kaoqinriqi=new Date(date.getTime());
        } catch (ParseException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
            this.kaoqinriqi=null;
        }

    }
    @Override
    public String toString() {
        return "User [id=" + id + ", name=" + name + ", sex=" + sex + ", kaoqin=" + kaoqin + ", kaoqinriqi=" + kaoqinriqi
                + "]";
    }
}