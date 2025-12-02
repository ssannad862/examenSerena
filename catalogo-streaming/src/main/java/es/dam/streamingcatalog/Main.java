package es.dam.streamingcatalog;

import java.util.List;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import es.dam.streamingcatalog.model.Pelicula;
import es.dam.streamingcatalog.repository.CatalogoDAO;

/**
 * Hello world!
 *
 */
public class Main {
    public static void main(String[] args) {
        SessionFactory sessionFactory = new Configuration()
                .configure("hibernate.cfg.xml")
                .buildSessionFactory();

        // crear DAO
        CatalogoDAO dao = new CatalogoDAO(sessionFactory);

        // crear estudio
        Long estudioId = dao.crearEstudio("Warner Bros", 1950);

        // crear dos películas asociadas al estudio
        Long pelicula1Id = dao.crearPelicula("Pelicula1", 2001, "Ciencia Ficción", estudioId);
        Long pelicula2Id = dao.crearPelicula("Pelicula2", 2002, "Ciencia Ficción", estudioId);

        // actualizar el año de una película
        System.out.println("\n actualizo año de pelicula1");
        boolean pelicula1 = dao.actualizarAnioPelicula(pelicula1Id, 2010);

        // buscar películas posteriores a un año
        System.out.println("\npeliculas que salieron despues de 2005");
        List<Pelicula> peliculasPosteriores = dao.findByAnioMayorQue(2005);

        for (Pelicula p : peliculasPosteriores) {
            System.out.println(p.getTitulo() + " (" + p.getAnioLanzamiento() + ")");
        }

        // eliminar el estudio y observar qué ocurre con películas y críticas
        System.out.println("\neliminando estudio");
        boolean eliminado = dao.eliminarEstudio(estudioId);
        if (eliminado) {
            System.out.println("estudio eliminado!");
        }

        // comprueba si las películas siguen existiendo
        Pelicula peliculaCheck = dao.obtenerPelicula(pelicula1Id);
        if (peliculaCheck == null) {
            System.out.println("la pelicula fue eliminada!");
        }

        sessionFactory.close();
    }
}
