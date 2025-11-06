package PrimerTrimestre.Hibernate.Parte3;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

public class PokedexDAO {

    // INSERTAR usando objetos Hibernate
    public void insertPokedex(Pokedex pokedex) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.save(pokedex);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }
    }

    // LISTAR usando objetos Hibernate
    public List<Pokedex> getAllPokedex() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("FROM Pokedex", Pokedex.class).list();
        }
    }

    // MODIFICAR usando objetos Hibernate
    public void updatePokedex(Pokedex pokedex) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.update(pokedex);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }
    }

    // BUSCAR por ID
    public Pokedex getPokedexById(int id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Pokedex.class, id);
        }
    }

    // ELIMINAR TODO
    public void deleteAllPokedex() {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.createQuery("DELETE FROM Pokedex").executeUpdate();
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }
    }

    // Método toXML para Pokedex
    public String toXML(List<Pokedex> pokemons) {
        StringBuilder xml = new StringBuilder();
        xml.append("<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n");
        xml.append("<pokedex>\n");

        for (Pokedex p : pokemons) {
            xml.append("  <pokemon>\n");
            xml.append("    <id>").append(p.getId()).append("</id>\n");
            xml.append("    <nome>").append(p.getNome()).append("</nome>\n");
            xml.append("    <peso>").append(p.getPeso()).append("</peso>\n");
            xml.append("    <misc>").append(p.getMisc() != null ? p.getMisc() : "").append("</misc>\n");
            xml.append("  </pokemon>\n");
        }

        xml.append("</pokedex>");
        return xml.toString();
    }
}