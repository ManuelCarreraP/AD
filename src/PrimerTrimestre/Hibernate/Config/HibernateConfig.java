package PrimerTrimestre.Hibernate.Config;

import org.hibernate.SessionFactory;
import org.hibernate.boot.Metadata;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;

public class HibernateConfig {

    private static StandardServiceRegistry standardServiceRegistry;
    private static SessionFactory sessionFactory;

    static {
        try {
            // Usar la configuración por defecto que busca hibernate.cfg.xml en el classpath
            standardServiceRegistry = new StandardServiceRegistryBuilder()
                    .configure() // Sin parámetros, busca hibernate.cfg.xml automáticamente
                    .build();

            MetadataSources metadataSources = new MetadataSources(standardServiceRegistry);
            Metadata metadata = metadataSources.getMetadataBuilder().build();
            sessionFactory = metadata.getSessionFactoryBuilder().build();

            System.out.println("SessionFactory creada exitosamente");

        } catch (Exception e) {
            System.err.println("Error inicializando Hibernate: " + e.getMessage());
            e.printStackTrace();
            if (standardServiceRegistry != null) {
                StandardServiceRegistryBuilder.destroy(standardServiceRegistry);
            }
        }
    }

    public static SessionFactory getSessionFactory() {
        if (sessionFactory == null) {
            throw new IllegalStateException("SessionFactory no está inicializada. Revisa la configuración de Hibernate.");
        }
        return sessionFactory;
    }

    public static void shutdown() {
        if (sessionFactory != null) {
            sessionFactory.close();
        }
    }
}