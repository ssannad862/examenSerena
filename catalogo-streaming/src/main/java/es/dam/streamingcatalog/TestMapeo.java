package es.dam.streamingcatalog;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import es.dam.streamingcatalog.model.*;

public class TestMapeo {
    public static void main(String[] args) {
        System.out.println("=== INICIANDO TEST DE MAPEO ===\n");

        SessionFactory factory = null;

        try {
            // Crear SessionFactory
            System.out.println("1. Configurando Hibernate...");
            factory = new Configuration()
                    .configure("hibernate.cfg.xml")
                    .addAnnotatedClass(Critica.class)
                    .addAnnotatedClass(Estudio.class)
                    .addAnnotatedClass(Pelicula.class)
                    .buildSessionFactory();

            System.out.println("✅ Hibernate configurado correctamente");
            System.out.println("✅ Tablas creadas en la base de datos");
            System.out.println();
            System.out.println("🔍 Revisa tu base de datos para ver las tablas:");
            System.out.println("   - criticas");
            System.out.println("   - estudios");
            System.out.println("   - peliculas");

        } catch (Exception e) {
            System.err.println("❌ Error: " + e.getMessage());
            e.printStackTrace();
        } finally {
            if (factory != null) {
                factory.close();
                System.out.println();
                System.out.println("✅ SessionFactory cerrada correctamente");
            }
        }

        System.out.println("\n=== TEST COMPLETADO ===");
    }
}
