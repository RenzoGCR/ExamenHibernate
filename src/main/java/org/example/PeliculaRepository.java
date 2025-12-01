package org.example;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import jakarta.persistence.EntityNotFoundException;
import org.hibernate.Transaction;

import java.util.List;
import java.util.Optional;

public class PeliculaRepository implements Repository<Pelicula>{

    private final SessionFactory sessionFactory;
    public PeliculaRepository(SessionFactory sessionFactory) {
        this.sessionFactory=sessionFactory;
    }

    @Override
    public Pelicula save(Pelicula entity) {
        try (Session session = sessionFactory.openSession()) {
            session.beginTransaction();
            session.persist(entity);
            session.getTransaction().commit();
            return entity;
        }
    }

    @Override
    public Optional<Pelicula> delete(Pelicula entity) {
        try(Session session=sessionFactory.openSession()){
            session.beginTransaction();
            session.remove(entity);
            session.getTransaction().commit();
            return Optional.ofNullable(entity);
        }
    }

    @Override
    public Optional<Pelicula> deleteById(Integer id) {
        try(Session session=sessionFactory.openSession()){
            Pelicula pelicula = session.find(Pelicula.class,id);
            if(pelicula!=null){
                session.beginTransaction();
                session.remove(pelicula);
                session.getTransaction().commit();
            }
            return Optional.ofNullable(pelicula);
        }
    }

    @Override
    public Optional<Pelicula> findById(Integer id) {
        try(Session session=sessionFactory.openSession()){
            return Optional.ofNullable(session.find(Pelicula.class, id));
        }
    }

    @Override
    public List<Pelicula> findAll() {
        try(Session session=sessionFactory.openSession()){
            return session.createQuery("from Pelicula",Pelicula.class).list();
        }
    }

    @Override
    public Long count() {
        try(Session session=sessionFactory.openSession()){
            Long salida = session.createQuery("SELECT count(p) from Pelicula p",Long.class).getSingleResult();
            return salida;
        }
    }

}
