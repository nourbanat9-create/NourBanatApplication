package banat.nour.nourbanatapplication.Model.MyUserTable;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
@Entity
public class MyUser {
    @PrimaryKey(autoGenerate = true)//تحديد الصفة كمفتاح رئيسي والذي يُنتجح بشكل تلقائي
    public long id;
    @ColumnInfo(name = "full_Name")//اعطاء اسم جديد للعامود-الصفة في الجدول
    public String fullName;
    public String email;//بحالة لم يتم اعطاء اسم للعامود يكون اسم الصفه هو اسم العامود
    public String phone;
    public String Keyid;
    public String passw;

    public MyUser() {

    }

    @Override
    public String toString() {
        return "MyUser{" +
                "keyid=" + id +
                ", fullName='" + fullName + '\'' +
                ", email='" + email + '\'' +
                ", phone='" + phone + '\'' +
                ", passw='" + passw + '\'' +
                ", keyid='" + Keyid + '\'' +

                '}';
    }

    public String getFullName() {
        return fullName;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getPassw() {
        return passw;
    }

    public void setPassw(String passw) {
        this.passw = passw;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public long getKeyid() {
        return id;
    }

    public void setKeyid(String keyid) {
        this.Keyid = Keyid;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public MyUser(String fullName, String email, String passw) {
        this.fullName = fullName;
        this.email = email;
        this.passw = passw;
    }

}
