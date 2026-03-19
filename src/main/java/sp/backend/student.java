package sp.backend;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

import java.security.PrivateKey;

@Entity
public class student {
    @Id
    private int sid;
    @Column
    private String sname;
    private String tech;

    public void setTech(String tech) {
        this.tech = tech;
    }
    public String getTech() {
        return tech;
    }

    public void setSid(int sid) {
        this.sid = sid;
    }

    public int getSid() {
        return sid;
    }

    public void setSname(String sname) {
        this.sname = sname;
    }

    public String getSname() {
        return sname;
    }

    @Override
    public String toString() {
        return "student{" +
                "sid=" + sid +
                ", sname='" + sname + '\'' +
                ", tech='" + tech + '\'' +
                '}';
    }
}
