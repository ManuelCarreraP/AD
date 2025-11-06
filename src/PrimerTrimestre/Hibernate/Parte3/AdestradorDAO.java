package PrimerTrimestre.Hibernate.Parte3;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.Date;
import java.util.List;

public class AdestradorDAO {

    // INSERTAR usando objetos Hibernate
    public void insertAdestrador(Adestrador adestrador) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.save(adestrador);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }
    }

    // LISTAR usando objetos Hibernate
    public List<Adestrador> getAllAdestradores() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("FROM Adestrador", Adestrador.class).list();
        }
    }

    // MODIFICAR usando objetos Hibernate
    public void updateAdestrador(Adestrador adestrador) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.update(adestrador);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }
    }

    // BUSCAR por ID
    public Adestrador getAdestradorById(int id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Adestrador.class, id);
        }
    }

    // ELIMINAR TODO
    public void deleteAllAdestradores() {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.createQuery("DELETE FROM Adestrador").executeUpdate();
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }
    }

    // Método toXML para Adestrador
    public String toXML(List<Adestrador> adestradores) {
        StringBuilder xml = new StringBuilder();
        xml.append("<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n");
        xml.append("<adestradores>\n");

        for (Adestrador a : adestradores) {
            xml.append("  <adestrador>\n");
            xml.append("    <id>").append(a.getId()).append("</id>\n");
            xml.append("    <nome>").append(a.getNome()).append("</nome>\n");
            xml.append("    <nacemento>").append(a.getNacemento()).append("</nacemento>\n");
            xml.append("  </adestrador>\n");
        }

        xml.append("</adestradores>");
        return xml.toString();
    }
}
