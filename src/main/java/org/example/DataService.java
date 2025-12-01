package org.example;

import jakarta.persistence.EntityNotFoundException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import java.util.List;


public class DataService {

    private final SessionFactory sessionFactory;

    public DataService(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    /**
     * HU1: Registra una nueva película en la base de datos.
     * @param pelicula La entidad Pelicula a guardar.
     * @return La película guardada.
     */
    public Pelicula registrarPelicula(Pelicula pelicula) {
        try (Session session = sessionFactory.openSession()) {
            session.beginTransaction();
            session.persist(pelicula);
            session.getTransaction().commit();
            return pelicula;
        }
    }

    /**
     * HU2: Añade una nueva opinión a una película existente.
     * @param peliculaId El ID de la película a la que se añadirá la opinión.
     * @param nuevaOpinion La nueva entidad Opinion a añadir.
     * @return La entidad Pelicula actualizada con la nueva opinión.
     * @throws EntityNotFoundException si no se encuentra ninguna película con el ID proporcionado.
     */
    public Pelicula addOpinionToPelicula(Integer peliculaId, Opinion nuevaOpinion) {
        try (Session session = sessionFactory.openSession()) {
            Transaction tx = session.beginTransaction();
            Pelicula pelicula = session.find(Pelicula.class, peliculaId);
            if (pelicula == null) {
                throw new EntityNotFoundException("No se encontró la película con ID: " + peliculaId);
            }
            pelicula.addOpinion(nuevaOpinion);
            tx.commit(); // Gracias a CascadeType.ALL, la nueva opinión se guarda automáticamente
            return pelicula;
        }
    }

    /**
     * HU3: Obtiene los títulos de las películas con al menos una opinión con puntuación igual o inferior a 3.
     * @return Una lista de títulos de películas que necesitan revisión.
     */
    public List<String> findTitulosDePeliculasARevisar() {
        try (Session session = sessionFactory.openSession()) {
            // DISTINCT asegura que cada título de película aparezca solo una vez.
            return session.createQuery("SELECT DISTINCT p.titulo FROM Pelicula p JOIN p.opiniones o WHERE o.puntuacion <= 3", String.class)
                    .list();
        }
    }

    /**
     * HU4: Obtiene todas las opiniones de un usuario específico.
     * @param usuario El nombre del usuario a buscar.
     * @return una lista de opiniones de ese usuario.
     */
    public List<Opinion> findOpinionesByUsuario(String usuario) {
        try (Session session = sessionFactory.openSession()) {
            return session.createQuery("from Opinion where usuario = :usuario", Opinion.class)
                    .setParameter("usuario", usuario)
                    .list();
        }
    }
}
