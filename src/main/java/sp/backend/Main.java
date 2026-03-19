package sp.backend;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Main {
    public static void main(String[] args) {
student s1 = new student();
s1.setSid(3);
s1.setSname("minu maharajan");
s1.setTech("c");
        Configuration config = new Configuration();
        config.addAnnotatedClass(sp.backend.student.class);
        config.configure("hibernate.cfg.xml");
        SessionFactory factory = config.buildSessionFactory();
        Session session =  factory.openSession();
        Transaction tran =  session.beginTransaction();
//        session.persist(s1);
//        session.merge(s1);
        student a1 = session.find(student.class,3);
        session.remove(a1);
     student d1=session.find(student.class,2);
        System.out.println(d1);
        tran.commit();
        session.close();
        factory.close();
    }
}