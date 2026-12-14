
package Electric_Bill_project;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class Operations {
    public static  EntityManagerFactory emf =Persistence.createEntityManagerFactory("ElectricBillPU");

    
    public static void UpdateCollector(long Collector_id,String pnumber)
    {
         EntityManager em = emf.createEntityManager();
    EntityTransaction tx = em.getTransaction();

    try {
        tx.begin();

        Collector c = em.find(Collector.class, Collector_id);

        if (c != null) {
            c.setPhone_Number(pnumber);
        }

        tx.commit();

    } catch (Exception e) {
        if (tx.isActive()) {
            tx.rollback();
        }
        e.printStackTrace();

    } finally {
        em.close();
    }
        }
    public static void DeleteCollector(long Collector_id){
     EntityManager em = emf.createEntityManager();
    EntityTransaction tx = em.getTransaction();

    try {
        tx.begin();

        Collector c = em.find(Collector.class, Collector_id);

        if (c != null) {
            em.remove(c);
        }

        tx.commit();

    } catch (Exception e) {
        if (tx.isActive()) {
            tx.rollback();
        }
            e.printStackTrace();
    } finally {
        em.close();
    }
}

}
