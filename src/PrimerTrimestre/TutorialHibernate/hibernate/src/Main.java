import config.HibernateConfig;
import org.hibernate.Session;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello world!");

        printDateTime();
        PostgresVersion();
        CRUD crud = new CRUD();
        crud.listAllComponentes();
        crud.listAllComposiciones();

        crud.deleteComponentes("c1");
        crud.deleteComponentes("c2");
        crud.deleteComponentes("c3");
        crud.deleteComponentes("c4");

        crud.createComponentes("c1", "vacuno", 5);
        crud.createComponentes("c2", "ovino", 20);
        crud.createComponentes("c3", "avicola", 10);
        crud.createComponentes("c4", "avicola", 5);

        crud.readComponentes("c1");

        crud.updateComponentes("c1", "bovino", 10);

        crud.readComponentes("c1");

        crud.deleteComponentes("c1");

        crud.listAllComponentes();

        crud.createComponentes("c1", "vacuno", 5);

        crud.deleteComposicion("p1", "c1");
        crud.deleteComposicion("p1", "c3");

        crud.deleteComposicion("p2", "c2");
        crud.deleteComposicion("p2", "c3");
        crud.deleteComposicion("p2", "c4");

        crud.deleteComposicion("p3", "c1");
        crud.deleteComposicion("p3", "c2");

        crud.deleteComposicion("p4", "c1");
        crud.deleteComposicion("p4", "c3");


        crud.createComposicion("p1", "c1", 400);
        crud.createComposicion("p1", "c3", 600);
        crud.createComposicion("p2", "c2", 600);
        crud.createComposicion("p2", "c3", 300);
        crud.createComposicion("p2", "c4", 200);
        crud.createComposicion("p3", "c1", 100);
        crud.createComposicion("p3", "c2", 200);
        crud.createComposicion("p4", "c1", 200);
        crud.createComposicion("p4", "c3", 200);

        crud.readComposicion("p1", "c1");

        crud.updateComposicion("p1", "c1", 500);

        crud.readComposicion("p1", "c1");

        crud.deleteComposicion("p1", "c1");


        crud.listAllComposiciones();

        crud.createComposicion("p1", "c1", 400);
    }

    public  static  void PostgresVersion()
    {
        try(Session session = HibernateConfig.getSessionFactory().openSession())
        {
            Object obj = session.createNativeQuery("SELECT VERSION()").getSingleResult();
            System.out.println(obj);
        }
    }

    public  static  void printDateTime()
    {
        try(Session session = HibernateConfig.getSessionFactory().openSession())
        {
            Object obj = session.createNativeQuery("SELECT NOW()").getSingleResult();
            System.out.println(obj);
        }
    }
}