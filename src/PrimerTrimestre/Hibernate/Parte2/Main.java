package PrimerTrimestre.Hibernate.Parte2;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        PokedexDAO pokedexDAO = new PokedexDAO();
        AdestradorDAO adestradorDAO = new AdestradorDAO();

        System.out.println("=== SECUENCIA CON OBJETOS Y MÉTODOS HIBERNATE ===");
        ejecutarSecuenciaConObjetos(pokedexDAO, adestradorDAO);

        System.out.println("\n\n=== SECUENCIA CON QUERIES HIBERNATE (HQL) ===");
        ejecutarSecuenciaConQueries(pokedexDAO, adestradorDAO);

        // Cerrar Hibernate
        HibernateUtil.shutdown();

        System.out.println("\n=== SECUENCIA COMPLETADA ===");
    }

    private static void ejecutarSecuenciaConObjetos(PokedexDAO pokedexDAO, AdestradorDAO adestradorDAO) {
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

            System.out.println("\n1. Insertando 10 pokemons en la pokedex con objetos...");
            for (int i = 1; i <= 10; i++) {
                Pokedex p = new Pokedex("Pokemon Objeto " + i, 10.0 + i, "Descripción " + i);
                pokedexDAO.insertPokedex(p);
            }

            System.out.println("\n2. Insertando 2 adestradores en la tabla adestrador con objetos...");
            Adestrador a1 = new Adestrador("Ash Ketchum", sdf.parse("1999-05-22"));
            Adestrador a2 = new Adestrador("Misty", sdf.parse("2000-08-15"));
            adestradorDAO.insertAdestrador(a1);
            adestradorDAO.insertAdestrador(a2);

            System.out.println("\n3. Listando pokemons en la pokedex:");
            List<Pokedex> pokedexList = pokedexDAO.getAllPokedex();
            pokedexList.forEach(System.out::println);

            System.out.println("\n4. Listando adestradores:");
            List<Adestrador> adestradorList = adestradorDAO.getAllAdestradores();
            adestradorList.forEach(System.out::println);

            System.out.println("\n5. Modificando dos adestradores con objetos...");
            if (!adestradorList.isEmpty()) {
                Adestrador ad1 = adestradorList.get(0);
                ad1.setNome("Ash Ketchum MODIFICADO");
                adestradorDAO.updateAdestrador(ad1);

                Adestrador ad2 = adestradorList.get(1);
                ad2.setNome("Misty MODIFICADA");
                adestradorDAO.updateAdestrador(ad2);
            }

            System.out.println("\n6. Modificando dos entradas en la pokedex con objetos...");
            if (!pokedexList.isEmpty()) {
                Pokedex p1 = pokedexList.get(0);
                p1.setNome("Pokemon 1 MODIFICADO");
                p1.setPeso(99.99);
                pokedexDAO.updatePokedex(p1);

                Pokedex p2 = pokedexList.get(1);
                p2.setNome("Pokemon 2 MODIFICADO");
                p2.setMisc("Misc modificado");
                pokedexDAO.updatePokedex(p2);
            }

            System.out.println("\n7. Listando pokemons en la pokedex después de modificar:");
            List<Pokedex> pokedexListModificado = pokedexDAO.getAllPokedex();
            pokedexListModificado.forEach(System.out::println);

            System.out.println("\n8. Listando adestradores después de modificar:");
            List<Adestrador> adestradorListModificado = adestradorDAO.getAllAdestradores();
            adestradorListModificado.forEach(System.out::println);

            System.out.println("\n9. Exportando pokemons a XML:");
            String xmlPokemons = pokedexDAO.toXML(pokedexListModificado);
            System.out.println(xmlPokemons);

            System.out.println("\n10. Exportando adestradores a XML:");
            String xmlAdestradores = adestradorDAO.toXML(adestradorListModificado);
            System.out.println(xmlAdestradores);

            System.out.println("\n11. Eliminando todos los datos de las tablas...");
            pokedexDAO.deleteAllPokedex();
            adestradorDAO.deleteAllAdestradores();

            System.out.println("\n12. Verificando que se eliminaron:");
            System.out.println("Pokemons en pokedex: " + pokedexDAO.getAllPokedex().size());
            System.out.println("Adestradores: " + adestradorDAO.getAllAdestradores().size());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void ejecutarSecuenciaConQueries(PokedexDAO pokedexDAO, AdestradorDAO adestradorDAO) {
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

            System.out.println("\n1. Insertando 10 pokemons en la pokedex con HQL...");
            for (int i = 1; i <= 10; i++) {
                pokedexDAO.insertPokedexWithHQL("Pokemon HQL " + i, 20.0 + i, "Descripción HQL " + i);
            }

            System.out.println("\n2. Insertando 2 adestradores en la tabla adestrador con HQL...");
            adestradorDAO.insertAdestradorWithHQL("Brock", sdf.parse("1998-03-10"));
            adestradorDAO.insertAdestradorWithHQL("Gary Oak", sdf.parse("1999-07-20"));

            System.out.println("\n3. Listando pokemons en la pokedex con HQL:");
            List<Pokedex> pokedexList = pokedexDAO.getAllPokedexWithHQL();
            pokedexList.forEach(System.out::println);

            System.out.println("\n4. Listando adestradores con HQL:");
            List<Adestrador> adestradorList = adestradorDAO.getAllAdestradoresWithHQL();
            adestradorList.forEach(System.out::println);

            System.out.println("\n5. Modificando dos adestradores con HQL...");
            if (!adestradorList.isEmpty()) {
                adestradorDAO.updateAdestradorWithHQL(adestradorList.get(0).getId(), "Brock MODIFICADO", sdf.parse("1998-03-10"));
                adestradorDAO.updateAdestradorWithHQL(adestradorList.get(1).getId(), "Gary Oak MODIFICADO", sdf.parse("1999-07-20"));
            }

            System.out.println("\n6. Modificando dos entradas en la pokedex con HQL...");
            if (!pokedexList.isEmpty()) {
                pokedexDAO.updatePokedexWithHQL(pokedexList.get(0).getId(), "Pokemon HQL 1 MODIFICADO", 88.88, "Misc HQL modificado");
                pokedexDAO.updatePokedexWithHQL(pokedexList.get(1).getId(), "Pokemon HQL 2 MODIFICADO", 77.77, "Misc HQL modificado 2");
            }

            System.out.println("\n7. Listando pokemons en la pokedex después de modificar:");
            List<Pokedex> pokedexListModificado = pokedexDAO.getAllPokedexWithHQL();
            pokedexListModificado.forEach(System.out::println);

            System.out.println("\n8. Listando adestradores después de modificar:");
            List<Adestrador> adestradorListModificado = adestradorDAO.getAllAdestradoresWithHQL();
            adestradorListModificado.forEach(System.out::println);

            System.out.println("\n9. Exportando pokemons a XML:");
            String xmlPokemons = pokedexDAO.toXML(pokedexListModificado);
            System.out.println(xmlPokemons);

            System.out.println("\n10. Exportando adestradores a XML:");
            String xmlAdestradores = adestradorDAO.toXML(adestradorListModificado);
            System.out.println(xmlAdestradores);

            System.out.println("\n11. Eliminando todos los datos de las tablas con HQL...");
            pokedexDAO.deleteAllPokedexWithHQL();
            adestradorDAO.deleteAllAdestradoresWithHQL();

            System.out.println("\n12. Verificando que se eliminaron:");
            System.out.println("Pokemons en pokedex: " + pokedexDAO.getAllPokedexWithHQL().size());
            System.out.println("Adestradores: " + adestradorDAO.getAllAdestradoresWithHQL().size());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}