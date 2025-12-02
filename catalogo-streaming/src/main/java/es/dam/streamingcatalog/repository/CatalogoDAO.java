package es.dam.streamingcatalog.repository;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import es.dam.streamingcatalog.model.Critica;
import es.dam.streamingcatalog.model.Estudio;
import es.dam.streamingcatalog.model.Pelicula;
import jakarta.persistence.EntityManager;

public class CatalogoDAO {
    private SessionFactory sessionFactory;

    public CatalogoDAO(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    // CREATE
    public Long crearCritica(String autor, int puntuacion, String comentario, Long peliculaId) {
        Session s = sessionFactory.openSession();
        Transaction tx = null;
        Long criticaId = null;

        try {
            tx = s.beginTransaction();

            // obtener pelicula por id
            Pelicula p = s.get(Pelicula.class, peliculaId);

            if (p == null) {
                System.out.println("La pelicula con id " + peliculaId + " no existe.");
                return null;
            }

            // crear critica
            Critica c = new Critica(autor, puntuacion, comentario, p);
            s.persist(c);
            criticaId = c.getId();

            // añadir critica a la pelicula
            p.getCriticas().add(c);

            tx.commit();
            System.out.println("Critica creada con id: " + criticaId);
            return criticaId;

        } catch (Exception e) {
            System.out.println("Error al crear la critica: " + e.getMessage());
        } finally {
            s.close();
        }
        return criticaId;
    }

    public Long crearEstudio(String nombre, int fundacion) {
        Session s = sessionFactory.openSession();
        Transaction tx = null;
        Long estudioId = null;

        try {
            tx = s.beginTransaction();

            // crear estudio y persistir
            Estudio e = new Estudio(nombre, fundacion);
            s.persist(e);

            estudioId = e.getId();

            tx.commit();
            System.out.println("Estudio creado con id: " + estudioId);
            return estudioId;

        } catch (Exception e) {
            System.out.println("Error al crear el estudio: " + e.getMessage());
        } finally {
            s.close();
        }
        return estudioId;
    }

    public Long crearPelicula(String titulo, int anioLanzamiento, String genero, Long estudioId) {
        Session s = sessionFactory.openSession();
        Transaction tx = null;
        Long peliculaId = null;

        try {
            tx = s.beginTransaction();

            // obtener estudio por id
            Estudio e = s.get(Estudio.class, estudioId);

            if (e == null) {
                System.out.println("El estudio con id " + estudioId + " no existe.");
                return null;
            }

            // crear pelicula y persistir
            Pelicula p = new Pelicula(titulo, anioLanzamiento, genero);
            p.setEstudio(e);
            s.persist(p);

            peliculaId = p.getId();

            // añadir pelicula al estudio
            e.getPeliculas().add(p);

            tx.commit();
            System.out.println("Pelicula creada con id: " + peliculaId);
            return peliculaId;

        } catch (Exception ex) {
            System.out.println("Error al crear la pelicula: " + ex.getMessage());
        } finally {
            s.close();
        }
        return peliculaId;
    }

    // UPDATE
    public boolean actualizarPuntuacionCritica(Long criticaId, int nuevaPuntuacion) {
        Session s = sessionFactory.openSession();
        Transaction tx = null;

        try {
            tx = s.beginTransaction();

            // obtener critica por id
            Critica c = s.get(Critica.class, criticaId);

            // imprimir error si la critica no existe
            if (c == null) {
                System.out.println("La critica con id " + criticaId + " no existe.");
                return false;
            }

            // actualizar puntuacion
            c.setPuntuacion(nuevaPuntuacion);

            tx.commit();
            System.out.println("Puntuacion de la critica actualizada a: " + nuevaPuntuacion);
            return true;

        } catch (Exception e) {
            System.out.println("Error al actualizar la puntuacion: " + e.getMessage());
        } finally {
            s.close();
        }
        return false;
    }

    public boolean actualizarFundacionEstudio(Long estudioId, int nuevoAnioFundacion) {
        Session s = sessionFactory.openSession();
        Transaction tx = null;

        try {
            tx = s.beginTransaction();

            // obtener estudio por id
            Estudio e = s.get(Estudio.class, estudioId);

            // imprimir error si el estudio no existe
            if (e == null) {
                System.out.println("El estudio con id " + estudioId + " no existe.");
                return false;
            }

            // actualizar año de fundacion
            e.setFundacion(nuevoAnioFundacion);

            tx.commit();
            System.out.println("Año de fundacion del estudio actualizado a: " + nuevoAnioFundacion);
            return true;

        } catch (Exception ex) {
            System.out.println("Error al actualizar el año de fundación: " + ex.getMessage());
        } finally {
            s.close();
        }
        return false;
    }

    public boolean actualizarAnioPelicula(Long peliculaId, int nuevoAnio) {
        Session s = sessionFactory.openSession();
        Transaction tx = null;

        try {
            tx = s.beginTransaction();

            // obtener pelicula por id
            Pelicula p = s.get(Pelicula.class, peliculaId);

            // imprimir error si la pelicula no existe
            if (p == null) {
                System.out.println("La pelicula con id " + peliculaId + " no existe.");
                return false;
            }

            // actualizar año
            p.setAnioLanzamiento(nuevoAnio);

            tx.commit();
            System.out.println("Año de la película actualizado a: " + nuevoAnio);
            return true;

        } catch (Exception e) {
            System.out.println("Error al actualizar el año: " + e.getMessage());
        } finally {
            s.close();
        }
        return false;
    }

    // DELETE
    public boolean eliminarCritica(Long criticaId) {
        Session s = sessionFactory.openSession();
        Transaction tx = null;

        try {
            tx = s.beginTransaction();

            // obtener critica por id
            Critica c = s.get(Critica.class, criticaId);

            // imprimir error si la critica no existe
            if (c == null) {
                System.out.println("La critica con id " + criticaId + " no existe.");
                return false;
            }

            // eliminar critica
            s.remove(c);

            tx.commit();
            System.out.println("Critica eliminada con id: " + criticaId);
            return true;

        } catch (Exception e) {
            System.out.println("Error al eliminar la critica: " + e.getMessage());
        } finally {
            s.close();
        }
        return false;
    }

    public boolean eliminarEstudio(Long estudioId) {
        Session s = sessionFactory.openSession();
        Transaction tx = null;

        try {
            tx = s.beginTransaction();

            // obtener estudio por id
            Estudio e = s.get(Estudio.class, estudioId);

            // imprimir error si el estudio no existe
            if (e == null) {
                System.out.println("El estudio con id " + estudioId + " no existe.");
                return false;
            }

            // eliminar estudio
            s.remove(e);

            tx.commit();
            System.out.println("Estudio eliminado con id: " + estudioId);
            return true;

        } catch (Exception ex) {
            System.out.println("Error al eliminar el estudio: " + ex.getMessage());
        } finally {
            s.close();
        }
        return false;
    }

    public boolean eliminarPelicula(Long peliculaId) {
        Session s = sessionFactory.openSession();
        Transaction tx = null;

        try {
            tx = s.beginTransaction();

            // obtener pelicula por id
            Pelicula p = s.get(Pelicula.class, peliculaId);

            // imprimir error si la pelicula no existe
            if (p == null) {
                System.out.println("La pelicula con id " + peliculaId + " no existe.");
                return false;
            }

            // eliminar pelicula
            s.remove(p);

            tx.commit();
            System.out.println("Pelicula eliminada con id: " + peliculaId);
            return true;

        } catch (Exception e) {
            System.out.println("Error al eliminar la pelicula: " + e.getMessage());
        } finally {
            s.close();
        }
        return false;
    }

    // CONSULTA AVANZADA
    public List<Pelicula> findByAnioMayorQue(int anio) {
        try {
            Session session = sessionFactory.openSession();
            EntityManager em = session.getEntityManagerFactory().createEntityManager();

            String jpql = "SELECT p FROM Pelicula p WHERE p.anioLanzamiento > :anio";
            return em.createQuery(jpql, Pelicula.class)
                    .setParameter("anio", anio)
                    .getResultList();
        } catch (Exception e) {
            System.out.println("Error en la consulta avanzada: " + e.getMessage());
        }
        return null;
    }

    // READ
    public Pelicula obtenerPelicula(Long peliculaId) {
        Session s = sessionFactory.openSession();
        Pelicula pelicula = null;
        try {
            pelicula = s.get(Pelicula.class, peliculaId);
        } catch (Exception e) {
            System.out.println("Error al obtener la pelicula: " + e.getMessage());
        } finally {
            s.close();
        }
        return pelicula;
    }

    public Critica obtenerCritica(Long criticaId) {
        Session s = sessionFactory.openSession();
        Critica c = null;
        try {
            c = s.get(Critica.class, criticaId);
        } catch (Exception e) {
            System.out.println("Error al obtener la critica: " + e.getMessage());
        } finally {
            s.close();
        }
        return c;
    }
}
