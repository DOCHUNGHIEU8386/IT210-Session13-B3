package com.example.it210session13b3.entity;


import com.example.config.HibernateConfig;
import com.example.entity.*;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App {

    public static void main(String[] args) {

        AnnotationConfigApplicationContext ctx =
                new AnnotationConfigApplicationContext(HibernateConfig.class);

        SessionFactory sf = ctx.getBean(SessionFactory.class);

        Session session = sf.openSession();
        session.beginTransaction();

        // ===== TEST PRESCRIPTION =====
        Prescription p = new Prescription();
        p.setPatientName("Nguyen Van A");

        PrescriptionDetail d1 = new PrescriptionDetail();
        d1.setMedicineName("Paracetamol");
        d1.setQuantity(2);

        PrescriptionDetail d2 = new PrescriptionDetail();
        d2.setMedicineName("Amoxicillin");
        d2.setQuantity(1);

        p.addDetail(d1);
        p.addDetail(d2);

        // CHỈ SAVE CHA → CON AUTO SAVE (cascade)
        session.save(p);

        session.getTransaction().commit();
        session.close();

        ctx.close();

        System.out.println("DONE");
    }
}