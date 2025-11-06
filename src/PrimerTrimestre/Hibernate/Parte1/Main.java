package PrimerTrimestre.Hibernate.Parte1;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        PokedexDAO dao = new PokedexDAO();

        System.out.println("=== SECUENCIA CON OBJETOS Y MÉTODOS HIBERNATE ===");
        ejecutarSecuenciaConObjetos(dao);

        System.out.println("\n\n=== SECUENCIA CON QUERIES HIBERNATE (HQL) ===");
        ejecutarSecuenciaConQueries(dao);

        // Cerrar Hibernate
        HibernateUtil.shutdown();

        System.out.println("\n=== SECUENCIA COMPLETADA ===");
    }

    private static void ejecutarSecuenciaConObjetos(PokedexDAO dao) {
        System.out.println("\n1. Insertando 10 pokemons en la pokedex con objetos...");
        for (int i = 1; i <= 10; i++) {
            Pokedex p = new Pokedex("Pokemon Objeto " + i, 10.0 + i, "Descripción " + i);
            dao.insertPokedex(p);
        }

        System.out.println("\n2. Listando pokemons en la pokedex con objetos:");
        List<Pokedex> pokedexList = dao.getAllPokedex();
        pokedexList.forEach(System.out::println);

        System.out.println("\n3. Modificando dos entradas en la pokedex con objetos...");
        if (!pokedexList.isEmpty()) {
            Pokedex p1 = pokedexList.get(0);
            p1.setNome("Pokemon 1 MODIFICADO");
            p1.setPeso(99.99);
            dao.updatePokedex(p1);

            Pokedex p2 = pokedexList.get(1);
            p2.setNome("Pokemon 2 MODIFICADO");
            p2.setMisc("Misc modificado");
            dao.updatePokedex(p2);
        }

        System.out.println("\n4. Listando pokemons en la pokedex después de modificar:");
        dao.getAllPokedex().forEach(System.out::println);

        System.out.println("\n5. Eliminando todos los pokemons en la pokedex con objetos...");
        dao.deleteAllPokedex();

        System.out.println("\n6. Verificando que se eliminaron:");
        System.out.println("Número de registros: " + dao.getAllPokedex().size());
    }

    private static void ejecutarSecuenciaConQueries(PokedexDAO dao) {
        System.out.println("\n1. Insertando 10 pokemons en la pokedex con HQL...");
        for (int i = 1; i <= 10; i++) {
            dao.insertPokedexWithHQL("Pokemon HQL " + i, 20.0 + i, "Descripción HQL " + i);
        }

        System.out.println("\n2. Listando pokemons en la pokedex con HQL:");
        List<Pokedex> pokedexList = dao.getAllPokedexWithHQL();
        pokedexList.forEach(System.out::println);

        System.out.println("\n3. Modificando dos entradas en la pokedex con HQL...");
        if (!pokedexList.isEmpty()) {
            // Modificar el primer pokemon
            dao.updatePokedexWithHQL(pokedexList.get(0).getId(), "Pokemon HQL 1 MODIFICADO", 88.88, "Misc HQL modificado");

            // Modificar el segundo pokemon
            dao.updatePokedexWithHQL(pokedexList.get(1).getId(), "Pokemon HQL 2 MODIFICADO", 77.77, "Misc HQL modificado 2");
        }

        System.out.println("\n4. Listando pokemons en la pokedex después de modificar:");
        dao.getAllPokedexWithHQL().forEach(System.out::println);

        System.out.println("\n5. Eliminando todos los pokemons en la pokedex con HQL...");
        dao.deleteAllPokedexWithHQL();

        System.out.println("\n6. Verificando que se eliminaron:");
        System.out.println("Número de registros: " + dao.getAllPokedexWithHQL().size());
    }
}