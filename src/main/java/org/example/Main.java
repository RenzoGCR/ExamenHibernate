package org.example;

import org.hibernate.SessionFactory;

import java.util.List;


public class Main {
    public static void main(String[] args) {
        SessionFactory factory = DataProvider.getSessionFactory();
        if (factory == null) {
            System.err.println("No se pudo crear la SessionFactory de Hibernate.");
            return;
        }

        // Instanciamos la capa de servicio que contiene toda la lógica de negocio.
        DataService dataService = new DataService(factory);

        System.out.println("\n--- INICIANDO PRUEBAS DE HISTORIAS DE USUARIO ---");

        // --- HU1: Registrar una nueva película ---
        System.out.println("\n[HU1] Registrando nuevas películas...");
        Pelicula pelicula1 = new Pelicula();
        pelicula1.setTitulo("Inception");
        Pelicula peliculaGuardada1 = dataService.registrarPelicula(pelicula1);
        System.out.println("-> Película registrada: " + peliculaGuardada1.getTitulo() + " con ID: " + peliculaGuardada1.getId());

        Pelicula pelicula2 = new Pelicula();
        pelicula2.setTitulo("The Room");
        Pelicula peliculaGuardada2 = dataService.registrarPelicula(pelicula2);
        System.out.println("-> Película registrada: " + peliculaGuardada2.getTitulo() + " con ID: " + peliculaGuardada2.getId());

        // --- HU2: Añadir opiniones a películas existentes ---
        System.out.println("\n[HU2] Añadiendo opiniones a las películas...");
        Opinion opinion1 = new Opinion(null, "Un thriller psicológico increíble.", "Renzo", 5, null);
        dataService.addOpinionToPelicula(peliculaGuardada1.getId(), opinion1);
        System.out.println("-> Opinión añadida a '" + peliculaGuardada1.getTitulo() + "'");

        Opinion opinion2 = new Opinion(null, "Compleja pero gratificante.", "Ana", 4, null);
        dataService.addOpinionToPelicula(peliculaGuardada1.getId(), opinion2);
        System.out.println("-> Opinión añadida a '" + peliculaGuardada1.getTitulo() + "'");

        Opinion opinion3 = new Opinion(null, "Una película... peculiar. No la entendí.", "Carlos", 2, null);
        dataService.addOpinionToPelicula(peliculaGuardada2.getId(), opinion3);
        System.out.println("-> Opinión añadida a '" + peliculaGuardada2.getTitulo() + "'");

        Opinion opinion4 = new Opinion(null, "Me perdí con el guion, pero me reí.", "Renzo", 3, null);
        dataService.addOpinionToPelicula(peliculaGuardada2.getId(), opinion4);
        System.out.println("-> Opinión añadida a '" + peliculaGuardada2.getTitulo() + "'");

        // --- HU3: Listado de películas con baja puntuación ---
        System.out.println("\n[HU3] Obteniendo listado de películas a revisar (puntuación <= 3)...");
        List<String> peliculasARevisar = dataService.findTitulosDePeliculasARevisar();
        peliculasARevisar.forEach(titulo -> System.out.println("-> Revisar película: " + titulo));

        // --- HU4: Obtener opiniones de un usuario específico ---
        System.out.println("\n[HU4] Obteniendo todas las opiniones del usuario 'Renzo'...");
        List<Opinion> opinionesDeRenzo = dataService.findOpinionesByUsuario("Renzo");
        opinionesDeRenzo.forEach(opinion -> System.out.println("-> " + opinion));

        factory.close();
    }
}