package surya1.fsad1;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class App {

    public static void main(String[] args) {

        SessionFactory factory = new Configuration()
                .configure()
                .addAnnotatedClass(Obito.class)
                .buildSessionFactory();

        Session session = factory.openSession();

        Transaction t1 = session.beginTransaction();

        Obito p1 = new Obito();
        p1.setPname("Laptop");
        p1.setPprice(50000);
        p1.setPquant(5);
        p1.setPdescription("Gaming Laptop");

        Obito p2 = new Obito();
        p2.setPname("Phone");
        p2.setPprice(30000);
        p2.setPquant(10);
        p2.setPdescription("Android Phone");

        session.persist(p1);
        session.persist(p2);

        t1.commit();
        System.out.println("Multiple products inserted");

        Obito fetch = session.get(Obito.class, 1);
        if (fetch != null) {
            System.out.println("Fetched Product Name: " + fetch.getPname());
        }

        Transaction t2 = session.beginTransaction();

        Obito updateProduct = session.get(Obito.class, 1);
        if (updateProduct != null) {
            updateProduct.setPprice(55000);
            updateProduct.setPquant(7);
        }

        t2.commit();
        System.out.println("Product updated");

        Transaction t3 = session.beginTransaction();

        Obito deleteProduct = session.get(Obito.class, 2);
        if (deleteProduct != null) {
            session.remove(deleteProduct);
        }

        t3.commit();
        System.out.println("Product deleted");

        session.close();
        factory.close();
    }
}