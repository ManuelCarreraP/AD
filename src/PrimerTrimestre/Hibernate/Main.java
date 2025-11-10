package PrimerTrimestre.Hibernate;

import PrimerTrimestre.Hibernate.Model.AdestradorModel;
import PrimerTrimestre.Hibernate.Model.PokedexModel;
import PrimerTrimestre.Hibernate.Model.PokemonModel;
import PrimerTrimestre.Hibernate.Services.AdestradorService;
import PrimerTrimestre.Hibernate.Services.PokedexService;
import PrimerTrimestre.Hibernate.Services.PokemonService;
import PrimerTrimestre.Hibernate.XML.AdestradorXML;
import PrimerTrimestre.Hibernate.XML.LeerXML;

import java.sql.Date;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        // INSTANCIAS DE SERVICIOS
        AdestradorService adestradorService = new AdestradorService();
        PokedexService pokedexService = new PokedexService();
        PokemonService pokemonService = new PokemonService();

        System.out.println("SECUENCIA CON OBJETOS HIBERNATE");

        // ========== FASE 1: INSERCIONES ==========
        System.out.println("\n--- FASE 1: CREACION DE DATOS ---");

        // CREAR ADESTRADORES
        System.out.println("1. Creando adestradores...");
        adestradorService.crearAdestrador("Ash", Date.valueOf("1990-05-22"));
        adestradorService.crearAdestrador("Misty", Date.valueOf("1992-08-12"));

        try { Thread.sleep(500); } catch (InterruptedException e) {}

        // CREAR POKEDEX
        System.out.println("2. Creando pokedex (10 entradas)...");
        pokedexService.crearPokedex("Pikachu", 6.0, "Electrico");
        pokedexService.crearPokedex("Charmander", 8.5, "Fuego");
        pokedexService.crearPokedex("Bulbasaur", 6.9, "Planta");
        pokedexService.crearPokedex("Squirtle", 9.0, "Agua");
        pokedexService.crearPokedex("Caterpie", 2.9, "Bicho");
        pokedexService.crearPokedex("Pidgey", 1.8, "Normal");
        pokedexService.crearPokedex("Rattata", 3.5, "Normal");
        pokedexService.crearPokedex("Spearow", 2.0, "Normal");
        pokedexService.crearPokedex("Ekans", 6.9, "Veneno");
        pokedexService.crearPokedex("Sandshrew", 12.0, "Tierra");

        try { Thread.sleep(500); } catch (InterruptedException e) {}

        // VERIFICAR DATOS CREADOS CON IDs REALES
        System.out.println("3. Verificando datos creados...");
        List<AdestradorModel> adestradoresDebug = adestradorService.listarAdestrador();
        List<PokedexModel> pokedexDebug = pokedexService.listarPokedex();

        System.out.println("   Adestradores creados: " + (adestradoresDebug != null ? adestradoresDebug.size() : 0));
        System.out.println("   Pokedex creados: " + (pokedexDebug != null ? pokedexDebug.size() : 0));

        // MOSTRAR IDs REALES
        if (adestradoresDebug != null && pokedexDebug != null) {
            System.out.println("\n   IDs REALES creados:");
            System.out.println("   Adestradores:");
            for (AdestradorModel a : adestradoresDebug) {
                System.out.println("     ID: " + a.getId() + " - " + a.getNome());
            }
            System.out.println("   Pokedex (primeros 5):");
            for (int i = 0; i < Math.min(5, pokedexDebug.size()); i++) {
                PokedexModel p = pokedexDebug.get(i);
                System.out.println("     ID: " + p.getId() + " - " + p.getNome());
            }
        }

        // CREAR POKEMONS USANDO IDs REALES
        System.out.println("4. Creando pokemons (12 total)...");

        if (adestradoresDebug != null && pokedexDebug != null && adestradoresDebug.size() >= 2 && pokedexDebug.size() >= 10) {
            int ashId = adestradoresDebug.get(0).getId();
            int mistyId = adestradoresDebug.get(1).getId();

            // 6 pokemons para Ash
            pokemonService.crearPokemon("Pikachu1", new java.util.Date(), pokedexDebug.get(0).getId(), ashId);
            pokemonService.crearPokemon("Charmander1", new java.util.Date(), pokedexDebug.get(1).getId(), ashId);
            pokemonService.crearPokemon("Bulbasaur1", new java.util.Date(), pokedexDebug.get(2).getId(), ashId);
            pokemonService.crearPokemon("Squirtle1", new java.util.Date(), pokedexDebug.get(3).getId(), ashId);
            pokemonService.crearPokemon("Caterpie1", new java.util.Date(), pokedexDebug.get(4).getId(), ashId);
            pokemonService.crearPokemon("Pidgey1", new java.util.Date(), pokedexDebug.get(5).getId(), ashId);

            // 6 pokemons para Misty
            pokemonService.crearPokemon("Rattata2", new java.util.Date(), pokedexDebug.get(6).getId(), mistyId);
            pokemonService.crearPokemon("Spearow2", new java.util.Date(), pokedexDebug.get(7).getId(), mistyId);
            pokemonService.crearPokemon("Ekans2", new java.util.Date(), pokedexDebug.get(8).getId(), mistyId);
            pokemonService.crearPokemon("Sandshrew2", new java.util.Date(), pokedexDebug.get(9).getId(), mistyId);
            pokemonService.crearPokemon("Pikachu2", new java.util.Date(), pokedexDebug.get(0).getId(), mistyId);
            pokemonService.crearPokemon("Charmander2", new java.util.Date(), pokedexDebug.get(1).getId(), mistyId);
        } else {
            System.out.println("   ERROR: No hay suficientes adestradores o pokedex para crear pokemons");
        }

        try { Thread.sleep(500); } catch (InterruptedException e) {}

        // ========== FASE 2: LISTADOS ==========
        System.out.println("\n--- FASE 2: LISTADO DE DATOS ---");

        System.out.println("5. Listando pokedex:");
        List<PokedexModel> pokedexList = pokedexService.listarPokedex();
        if (pokedexList != null) {
            for (PokedexModel p : pokedexList) {
                System.out.println("   " + p);
            }
        }

        System.out.println("\n6. Listando adestradores:");
        List<AdestradorModel> adestradorList = adestradorService.listarAdestrador();
        if (adestradorList != null) {
            for (AdestradorModel a : adestradorList) {
                System.out.println("   " + a);
            }
        }

        System.out.println("\n7. Listando pokemons:");
        List<PokemonModel> pokemonList = pokemonService.listarPokemon();
        if (pokemonList != null && !pokemonList.isEmpty()) {
            for (PokemonModel p : pokemonList) {
                System.out.println("   " + p);
            }
            System.out.println("   Total pokemons: " + pokemonList.size());
        } else {
            System.out.println("   AVISO: No hay pokemons en la base de datos");
            // Continuar con el resto del programa aunque no haya pokemons
        }

        // ========== FASE 3: EXPORTACION XML ==========
        System.out.println("\n--- FASE 3: EXPORTACION XML ---");

        System.out.println("8. Exportando adestradores a XML...");
        if (adestradorList != null) {
            AdestradorXML.XMLAdestrador(adestradorList);
            System.out.println("   Archivo 'XML Adestrador.xml' creado exitosamente");
        }

        System.out.println("9. Leyendo archivo XML...");
        LeerXML.leerXML();

        // ========== FASE 4: MODIFICACIONES ==========
        System.out.println("\n--- FASE 4: MODIFICACIONES ---");

        System.out.println("10. Modificando entradas...");

        if (pokedexList != null && pokedexList.size() >= 2) {
            // Modificar 2 pokedex usando IDs reales
            pokedexService.actualizarCamposPokedex(pokedexList.get(0).getId(), "RAICHU", 30.0, "Evolucion de Pikachu");
            pokedexService.actualizarCamposPokedex(pokedexList.get(1).getId(), "CHARIZARD", 90.5, "Evolucion final");
        }

        if (adestradorList != null && adestradorList.size() >= 2) {
            // Modificar 2 adestradores usando IDs reales
            adestradorService.actualizarAdestrador(adestradorList.get(0).getId(), "ASH KETCHUM", Date.valueOf("1990-05-22"));
            adestradorService.actualizarAdestrador(adestradorList.get(1).getId(), "MISTY WATER", Date.valueOf("1992-08-12"));
        }

        if (pokemonList != null && pokemonList.size() >= 8) {
            // Modificar 4 pokemons usando IDs reales
            pokemonService.actualizarPokemon(pokemonList.get(0).getId(), "PIKACHU_MOD", new java.util.Date());
            pokemonService.actualizarPokemon(pokemonList.get(1).getId(), "CHARMANDER_MOD", new java.util.Date());
            if (pokemonList.size() >= 8) {
                pokemonService.actualizarPokemon(pokemonList.get(6).getId(), "RATTATA_MOD", new java.util.Date());
                pokemonService.actualizarPokemon(pokemonList.get(7).getId(), "SPEAROW_MOD", new java.util.Date());
            }
        }

        // ========== FASE 5: LISTADOS POST-MODIFICACION ==========
        System.out.println("\n--- FASE 5: LISTADOS POST-MODIFICACION ---");

        System.out.println("11. Listando pokedex despues de modificar:");
        List<PokedexModel> pokedexModificado = pokedexService.listarPokedex();
        if (pokedexModificado != null) {
            for (PokedexModel p : pokedexModificado) {
                System.out.println("   " + p);
            }
        }

        System.out.println("\n12. Listando adestradores despues de modificar:");
        List<AdestradorModel> adestradorModificado = adestradorService.listarAdestrador();
        if (adestradorModificado != null) {
            for (AdestradorModel a : adestradorModificado) {
                System.out.println("   " + a);
            }
        }

        System.out.println("\n13. Listando pokemons despues de modificar:");
        List<PokemonModel> pokemonModificado = pokemonService.listarPokemon();
        if (pokemonModificado != null) {
            for (PokemonModel p : pokemonModificado) {
                System.out.println("   " + p);
            }
        }

        // ========== FASE 6: ELIMINACION ==========
        System.out.println("\n--- FASE 6: ELIMINACION DE DATOS ---");

        System.out.println("14. Eliminando todos los datos...");

        // Primero pokemons (por las foreign keys)
        List<PokemonModel> pokemonsParaEliminar = pokemonService.listarPokemon();
        if (pokemonsParaEliminar != null && !pokemonsParaEliminar.isEmpty()) {
            System.out.println("   Eliminando " + pokemonsParaEliminar.size() + " pokemons...");
            for (PokemonModel p : pokemonsParaEliminar) {
                pokemonService.eliminarPokemon(p.getId());
            }
        } else {
            System.out.println("   No hay pokemons para eliminar");
        }

        // Luego adestradores
        List<AdestradorModel> adestradoresParaEliminar = adestradorService.listarAdestrador();
        if (adestradoresParaEliminar != null && !adestradoresParaEliminar.isEmpty()) {
            System.out.println("   Eliminando " + adestradoresParaEliminar.size() + " adestradores...");
            for (AdestradorModel a : adestradoresParaEliminar) {
                adestradorService.eliminarAdestrador(a.getId());
            }
        }

        // Finalmente pokedex
        List<PokedexModel> pokedexParaEliminar = pokedexService.listarPokedex();
        if (pokedexParaEliminar != null && !pokedexParaEliminar.isEmpty()) {
            System.out.println("   Eliminando " + pokedexParaEliminar.size() + " pokedex...");
            for (PokedexModel p : pokedexParaEliminar) {
                pokedexService.eliminarPokedex(p.getId());
            }
        }

        System.out.println("SECUENCIA COMPLETADA EXITOSAMENTE");
    }
}