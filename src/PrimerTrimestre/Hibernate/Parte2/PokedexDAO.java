package PrimerTrimestre.Hibernate.Parte2;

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

    // INSERTAR usando HQL
    public void insertPokedexWithHQL(String nome, Double peso, String misc) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            String hql = "INSERT INTO Pokedex (nome, peso, misc) VALUES (:nome, :peso, :misc)";
            Query query = session.createQuery(hql);
            query.setParameter("nome", nome);
            query.setParameter("peso", peso);
            query.setParameter("misc", misc);
            query.executeUpdate();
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

    // LISTAR usando HQL
    public List<Pokedex> getAllPokedexWithHQL() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            String hql = "FROM Pokedex p";
            Query<Pokedex> query = session.createQuery(hql, Pokedex.class);
            return query.list();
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

    // MODIFICAR usando HQL
    public void updatePokedexWithHQL(int id, String novoNome, Double novoPeso, String novaMisc) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            String hql = "UPDATE Pokedex SET nome = :nome, peso = :peso, misc = :misc WHERE id = :id";
            Query query = session.createQuery(hql);
            query.setParameter("nome", novoNome);
            query.setParameter("peso", novoPeso);
            query.setParameter("misc", novaMisc);
            query.setParameter("id", id);
            query.executeUpdate();
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }
    }

    // ELIMINAR TODO usando objetos Hibernate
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

    // ELIMINAR TODO usando HQL
    public void deleteAllPokedexWithHQL() {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            String hql = "DELETE FROM Pokedex";
            Query query = session.createQuery(hql);
            query.executeUpdate();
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
            xml.append("    <misc>").append(p.getMisc()).append("</misc>\n");
            xml.append("  </pokemon>\n");
        }

        xml.append("</pokedex>");
        return xml.toString();
    }
}