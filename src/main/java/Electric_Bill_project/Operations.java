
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
    public static void DeleteBill(int Bill_number){
     EntityManager em = emf.createEntityManager();
    EntityTransaction tx = em.getTransaction();

    try {
        tx.begin();

        Bill b = em.find(Bill.class, Bill_number);

        if (b != null) {
            em.remove(b);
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
