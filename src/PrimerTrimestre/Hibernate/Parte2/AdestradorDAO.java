package PrimerTrimestre.Hibernate.Parte2;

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

    // INSERTAR usando HQL
    public void insertAdestradorWithHQL(String nome, Date nacemento) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            String hql = "INSERT INTO Adestrador (nome, nacemento) VALUES (:nome, :nacemento)";
            Query query = session.createQuery(hql);
            query.setParameter("nome", nome);
            query.setParameter("nacemento", nacemento);
            query.executeUpdate();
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

    // LISTAR usando HQL
    public List<Adestrador> getAllAdestradoresWithHQL() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            String hql = "FROM Adestrador a";
            Query<Adestrador> query = session.createQuery(hql, Adestrador.class);
            return query.list();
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

    // MODIFICAR usando HQL
    public void updateAdestradorWithHQL(int id, String novoNome, Date novoNacemento) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            String hql = "UPDATE Adestrador SET nome = :nome, nacemento = :nacemento WHERE id = :id";
            Query query = session.createQuery(hql);
            query.setParameter("nome", novoNome);
            query.setParameter("nacemento", novoNacemento);
            query.setParameter("id", id);
            query.executeUpdate();
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }
    }

    // ELIMINAR TODO usando objetos Hibernate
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

    // ELIMINAR TODO usando HQL
    public void deleteAllAdestradoresWithHQL() {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            String hql = "DELETE FROM Adestrador";
            Query query = session.createQuery(hql);
            query.executeUpdate();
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