import config.HibernateConfig;
import models.Componentes;
import models.Composicion;
import models.ComposicionPK;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class CRUD {

    public void createComponentes(String codc, String nomec, int graxa) {
        try (Session session = HibernateConfig.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();

            Componentes newComponentes = new Componentes(codc, nomec, graxa);
            session.save(newComponentes);

            transaction.commit();
        } catch (Exception e) {
            System.out.println("Error while creating Componentes: " + e.getMessage());
        }
    }

    public void readComponentes(String codc) {
        try (Session session = HibernateConfig.getSessionFactory().openSession()) {
            session.beginTransaction();
            Componentes componentes = session.get(Componentes.class, codc);

            if (componentes != null) {
                System.out.println("Component: " + componentes.getNomec() + ", Graxa: " + componentes.getGraxa());
            } else {
                System.out.println("Component with codc " + codc + " not found.");
            }

            session.getTransaction().commit();
        }
    }

    public void updateComponentes(String codc, String newNomec, int newGraxa) {
        try (Session session = HibernateConfig.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();
            Componentes componentes = session.get(Componentes.class, codc);

            if (componentes != null) {
                componentes.setNomec(newNomec);
                componentes.setGraxa(newGraxa);
                session.update(componentes);
            }

            transaction.commit();
        } catch (Exception e) {
            System.out.println("Error while updating Componentes: " + e.getMessage());
        }
    }

    public void deleteComponentes(String codc) {
        try (Session session = HibernateConfig.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();
            Componentes componentes = session.get(Componentes.class, codc);

            if (componentes != null) {
                session.delete(componentes);
            }

            transaction.commit();
        } catch (Exception e) {
            System.out.println("Error while deleting Componentes: " + e.getMessage());
        }
    }

    public void listAllComponentes() {
        try (Session session = HibernateConfig.getSessionFactory().openSession()) {
            session.beginTransaction();
            List<Componentes> componentesList = session.createQuery("from Componentes", Componentes.class).getResultList();

            for (Componentes componentes : componentesList) {
                System.out.println("Codc: "+ componentes.getCodc() + ", Component: " + componentes.getNomec() + ", Graxa: " + componentes.getGraxa());
            }

            session.getTransaction().commit();
        }
    }

    public void createComposicion(String codp, String codc, int peso) {
        try (Session session = HibernateConfig.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();

            // Find the Componentes object by codc
            Componentes componentes = session.get(Componentes.class, codc);
            if (componentes != null) {
                // Create Composicion and associate it with Componentes
                ComposicionPK composicionPK = new ComposicionPK(codp, codc);
                Composicion composicion = new Composicion(composicionPK, peso);
                composicion.setComponentes(componentes);

                session.save(composicion);
            } else {
                System.out.println("Componentes with codc " + codc + " not found.");
            }

            transaction.commit();
        } catch (Exception e) {
            System.out.println("Error while creating Composicion: " + e.getMessage());
        }
    }

    public void readComposicion(String codp, String codc) {
        try (Session session = HibernateConfig.getSessionFactory().openSession()) {
            session.beginTransaction();

            ComposicionPK composicionPK = new ComposicionPK(codp, codc);
            Composicion composicion = session.get(Composicion.class, composicionPK);

            if (composicion != null) {
                System.out.println("Composicion (codp: " + composicion.getCodp() + ", codc: " + composicion.getCodc() + ") - Peso: " + composicion.getPeso());
                System.out.println("Componentes: " + composicion.getComponentes().getNomec());
            } else {
                System.out.println("Composicion with codp: " + codp + " and codc: " + codc + " not found.");
            }

            session.getTransaction().commit();
        }
    }

    public void updateComposicion(String codp, String codc, int newPeso) {
        try (Session session = HibernateConfig.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();

            ComposicionPK composicionPK = new ComposicionPK(codp, codc);
            Composicion composicion = session.get(Composicion.class, composicionPK);

            if (composicion != null) {
                composicion.setPeso(newPeso);
                session.update(composicion);
            } else {
                System.out.println("Composicion with codp: " + codp + " and codc: " + codc + " not found.");
            }

            transaction.commit();
        } catch (Exception e) {
            System.out.println("Error while updating Composicion: " + e.getMessage());
        }
    }

    public void deleteComposicion(String codp, String codc) {
        try (Session session = HibernateConfig.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();

            ComposicionPK composicionPK = new ComposicionPK(codp, codc);
            Composicion composicion = session.get(Composicion.class, composicionPK);

            if (composicion != null) {
                session.delete(composicion);
            } else {
                System.out.println("Composicion with codp: " + codp + " and codc: " + codc + " not found.");
            }

            transaction.commit();
        } catch (Exception e) {
            System.out.println("Error while deleting Composicion: " + e.getMessage());
        }
    }

    public void listAllComposiciones() {
        try (Session session = HibernateConfig.getSessionFactory().openSession()) {
            session.beginTransaction();
            List<Composicion> composicionesList = session.createQuery("from Composicion", Composicion.class).getResultList();

            for (Composicion composicion : composicionesList) {
                System.out.println("Composicion (codp: " + composicion.getCodp() + ", codc: " + composicion.getCodc() + ") - Peso: " + composicion.getPeso());
                System.out.println("Componentes: " + composicion.getComponentes().getNomec());
            }

            session.getTransaction().commit();
        }catch (Exception e){
            System.out.println("componente not found");
        }
    }
}
