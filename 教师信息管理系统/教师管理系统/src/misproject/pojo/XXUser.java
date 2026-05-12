package misproject.pojo;


import java.sql.Date;
import java.text.ParseException;
import java.text.SimpleDateFormat;

/**
 * 数据表user的实体类
 */
public class XXUser {
    private int id;
    private String name;
    private String sex;
    private String kaoqinxinxi;
    private Date kaoqiriqi;
    public XXUser() {
        super();
    }
    public XXUser(String name, String sex, String kaoqinxinxi, Date kaoqiriqi) {
        super();
        this.name = name;
        this.sex = sex;
        this.kaoqinxinxi = kaoqinxinxi;
        this.kaoqiriqi = kaoqiriqi;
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
    public String getsex() {
        return sex;
    }
    public void setsex(String sex) {
        this.sex = sex;
    }
    public String getkaoqinxinxi() {
        return kaoqinxinxi;
    }
    public void setkaoqinxinxi(String kaoqinxinxi) {
        this.kaoqinxinxi = kaoqinxinxi;
    }
    public Date getkaoqiriqi() {
        return kaoqiriqi;
    }
    public void setkaoqiriqi(Date kaoqiriqi) {
        this.kaoqiriqi = kaoqiriqi;
    }
    public void setkaoqiriqi(String kaoqiriqi) {
        SimpleDateFormat format=new SimpleDateFormat("yyyy-MM-dd");
        java.util.Date date;
        try {
            date = format.parse(kaoqiriqi);
            this.kaoqiriqi=new Date(date.getTime());
        } catch (ParseException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
            this.kaoqiriqi=null;
        }

    }
    @Override
    public String toString() {
        return "XXUser [id=" + id + ", name=" + name + ", sex=" + sex + ", kaoqinxinxi=" + kaoqinxinxi + ", kaoqiriqi=" + kaoqiriqi
                + "]";
    }
}