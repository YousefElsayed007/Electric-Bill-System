package Electric_Bill_project;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import java.time.LocalDate; // أو java.sql.Date حسب نوع التاريخ في كلاس Bill

public class Elictric_projecth {

    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("ElectricBillPU");
        EntityManager em = emf.createEntityManager();

        try {
            em.getTransaction().begin();
            
            em.createNativeQuery(
    "TRUNCATE TABLE reading_history, bill, meter, place, phone_number, collector, customer RESTART IDENTITY CASCADE"
).executeUpdate();       //for clear table and start from 0;
            

            
            Customer c1 = new Customer("Youssef", "Hussein", "Zein");
            em.persist(c1);
            Customer c2 = new Customer("Youssef", "Elsayed", "fathi");
            em.persist(c2);
             Customer c3 = new Customer("Yassen", "Mohamed", "Kamal");
            em.persist(c3);
         
            
            Phone_number p1 = new Phone_number("01128330957", c1);
            em.persist(p1);
            Phone_number p2 = new Phone_number("01091303267", c2);
            em.persist(p2);
            
 
            Place place1 = new Place();
            place1.setCustomer(c1); 
            place1.setCity("Cairo");
            place1.setPostal_Code("146353");
            place1.setProperty_Type(Place.PropertyType.Residential);
            place1.setStreet_Name("Elhorreya");
            em.persist(place1);
            
            Place place2 = new Place();
            place2.setCustomer(c1); 
            place2.setCity("Giza");
             place2.setPostal_Code("146356");
            place2.setProperty_Type(Place.PropertyType.Residential);
            place2.setStreet_Name("Elmaleka");
            em.persist(place2);
            
             

           
            Collector col1 = new Collector();
            col1.setFirst_Name("Ahmed");
            col1.setLast_Name("Ali");
            col1.setPhone_Number("01098765472");
            em.persist(col1);
            
            Collector col2 = new Collector();
            col2.setFirst_Name("Samir");
            col2.setLast_Name("Fawzy");
            col2.setPhone_Number("01557667619");
            em.persist(col2);
            

            
           
            
            Meter m1 =new Meter("Cody","Working",c1);
           
          //  m1.setReadingHistories();
          em.persist(m1);
          
          Meter m2 =new Meter("Cody","Working",c2);
           
          //  m1.setReadingHistories(readingHistories);
          em.persist(m2);
             
          Reading_History reading1 = new Reading_History(1500L,1200L,new java.util.Date(),m1);
            reading1.setConsumption();

            em.persist(reading1);

            Reading_History reading2 = new Reading_History(1850L,1500L,new java.util.Date(), m2);
            reading2.setConsumption();

            em.persist(reading2);
          
           Bill b1 = new Bill(2.5,"North cairo",LocalDate.of(2026,11,1),LocalDate.of(2026,12,1),col1,c1,m1);
          b1.setEAmount(reading1);
           b1.setTotal_Cost();
          em.persist(b1);
          
              Bill b2 = new Bill(2.5,"North cairo",LocalDate.of(2026,11,1),LocalDate.of(2026,12,1),col2,c2,m2);
           b2.setEAmount(reading2);
           b2.setTotal_Cost();
              em.persist(b2);
          
              em.getTransaction().commit();
            System.out.println("=== ALL 5 ENTITIES SAVED SUCCESSFULLY ===");
              
            Operations.UpdateCollector(2L, "01003194034");                                    // bonus task
            Operations.DeleteCollector(1L);




            

           
            em.clear(); 
            Customer fetched = em.find(Customer.class, c1.getCustomer_id());
            

        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();
        } finally {
            if (em != null) em.close();
            if (emf != null) emf.close();
        }
    }
}
 
