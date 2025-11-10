package PrimerTrimestre.Hibernate.Services;

import PrimerTrimestre.Hibernate.Config.HibernateConfig;
import PrimerTrimestre.Hibernate.Model.AdestradorModel;
import PrimerTrimestre.Hibernate.Model.PokedexModel;
import PrimerTrimestre.Hibernate.Model.PokemonModel;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.Date;
import java.util.List;

public class PokemonService {

    /**
     * Crea un pokemon
     */
    public void crearPokemon(String nome, Date nacemento, int pokedexentry, int adestrador) {
        Session session = null;
        Transaction transaction = null;
        try {
            session = HibernateConfig.getSessionFactory().openSession();
            transaction = session.beginTransaction();

            System.out.println("Buscando Pokedex id: " + pokedexentry + " y Adestrador id: " + adestrador);

            // Buscar los objetos REALES, no IDs
            PokedexModel pokedex = session.find(PokedexModel.class, pokedexentry);
            AdestradorModel adestradorObj = session.find(AdestradorModel.class, adestrador);

            if (pokedex == null) {
                System.out.println("NO EXISTE Pokedex con id: " + pokedexentry);
                transaction.rollback();
                return;
            }
            if (adestradorObj == null) {
                System.out.println("NO EXISTE Adestrador con id: " + adestrador);
                transaction.rollback();
                return;
            }

            System.out.println("Encontrados: " + pokedex.getNome() + " y " + adestradorObj.getNome());

            // Crear el pokemon CON LOS OBJETOS, no con IDs
            PokemonModel pokemon = new PokemonModel();
            pokemon.setNome(nome);
            pokemon.setNacemento(nacemento);
            pokemon.setPokedexentry(pokedex);  // ← OBJETO completo
            pokemon.setAdestrador(adestradorObj); // ← OBJETO completo

            session.persist(pokemon); // Usar persist en lugar de save
            transaction.commit();

            System.out.println("POKEMON CREADO: " + nome + " | Pokedex: " + pokedex.getNome() + " | Adestrador: " + adestradorObj.getNome());

        } catch (Exception e) {
            System.out.println("ERROR creando pokemon '" + nome + "': " + e.getMessage());
            e.printStackTrace();
            if (transaction != null) {
                transaction.rollback();
            }
        } finally {
            if (session != null && session.isOpen()) {
                session.close();
            }
        }
    }


    /**
     * Lee pokemon por id
     */
    public PokemonModel leerPokemon(int id) {
        try (Session session = HibernateConfig.getSessionFactory().openSession()) {
            return session.get(PokemonModel.class, id);
        } catch (Exception e) {
            System.out.println("Erro ao ler o pokemon: " + e.getMessage());
            return null;
        }
    }

    /**
     * Actualiza pokemon
     */
    public void actualizarPokemon(int id, String novoNome, Date novoNacemento) {
        try (Session session = HibernateConfig.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();

            PokemonModel pokemon = session.get(PokemonModel.class, id);
            if (pokemon != null) {
                pokemon.setNome(novoNome);
                pokemon.setNacemento(novoNacemento);
                session.update(pokemon);
            }
            transaction.commit();
        } catch (Exception e) {
            System.out.println("Erro ao actualiza-lo pokemon: " + e.getMessage());
        }
    }

    /**
     * Elimina pokemon
     */
    public void eliminarPokemon(int id) {
        try (Session session = HibernateConfig.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();
            PokemonModel pokemon = session.get(PokemonModel.class, id);
            if (pokemon != null) {
                session.delete(pokemon);
            }
            transaction.commit();
        } catch (Exception e) {
            System.out.println("Erro ao eliminar pokemon: " + e.getMessage());
        }
    }

    /**
     * Lista todos los pokemons
     */
    public List<PokemonModel> listarPokemon() {
        try (Session session = HibernateConfig.getSessionFactory().openSession()) {
            return session.createQuery("FROM PokemonModel", PokemonModel.class).getResultList();
        } catch (Exception e) {
            System.out.println("Erro ao lista-los pokemons: " + e.getMessage());
            return null;
        }
    }
}