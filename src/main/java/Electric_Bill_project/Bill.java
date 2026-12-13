package Electric_Bill_project;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
public class Bill {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer Bill_number;

    @Column( nullable = false)
    private double Unit_Cost;
    
     @Column(name="eamount", nullable = false)
    private double EAmount;


    @Column(name="total_cost", nullable = false)
    private double Total_Cost;

    @Column( length = 40, nullable = false)
    private String Provider_Name;

    @Column(nullable = false)
    private LocalDate Starting_Period;

    @Column(name = "Ending_Period", nullable = false)
    private LocalDate Ending_Period ;
    
    @ManyToOne
    @JoinColumn(name = "collector_id",nullable = false)
    private Collector Collector_Id;    //collector relation
    
    @ManyToOne
    @JoinColumn(name = "customer_id",nullable = false)
    private Customer customer;       //customer relation
    
    @ManyToOne
    @JoinColumn(name="Meter_Id",nullable = false)
    private Meter meter ;             //meter relation

    public void setMeter(Meter meter) {
        this.meter = meter;
    }

    public Meter getMeter() {
        return meter;
    }

    public Bill(double Unit_Cost, String Provider_Name, LocalDate Starting_Period, LocalDate Ending_Period, Collector Collector_Id, Customer customer, Meter meter) {
        this.Unit_Cost = Unit_Cost;
        this.Provider_Name = Provider_Name;
        this.Starting_Period = Starting_Period;
        this.Ending_Period = Ending_Period;
        this.Collector_Id = Collector_Id;
        this.customer = customer;
        this.meter = meter;
        
    }

    
    public Bill() {
}

    
    
    
   //constractor
    

    public Integer getBill_number() {
        return Bill_number;
    }                                                               // bil number

    public void setBill_number(Integer Bill_number) {
        this.Bill_number = Bill_number;
    }

    public double getUnit_Cost() {
        return Unit_Cost;
    }                                                                   //unit cost

    public void setUnit_Cost(double Unit_Cost) {
    if (Unit_Cost > 0) {
        this.Unit_Cost = Unit_Cost;
    } else {
        throw new IllegalArgumentException("Unit cost can't be negative number");
    }
}


    public String getProvider_Name() {
        return Provider_Name;
    }
                                                                        //provider name
    public void setProvider_Name(String Provider_Name) {
        this.Provider_Name = Provider_Name;
    }

    public LocalDate getStarting_Period() {
        return Starting_Period;
    }
                                                                            //start period
    public void setStarting_Period(LocalDate Starting_Period) {
        this.Starting_Period = Starting_Period;
    }

    public LocalDate getEnding_Period() {
        return Ending_Period;
    }
                                                                    //end priod
    public void setEnding_Period(LocalDate Ending_Period) {
        this.Ending_Period = (Ending_Period != null) ? Ending_Period : LocalDate.now();
    }
    
    public Collector getCollector_Id() {
        return Collector_Id;
    }
                                                                //collector
    public void setCollector_Id(Collector Collector_Id) {
        this.Collector_Id = Collector_Id;
    }                                                   

    public Customer getCustomer() {
        return customer;
    }                                                   // customer

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public double getTotal_Cost() {
        return Total_Cost;
    }

    public void setTotal_Cost() {
               this.Total_Cost = Unit_Cost*EAmount;
        if (Total_Cost < 0) {
            throw new IllegalArgumentException("Total_Cost can't be negative number");
        }
    }

    public double getEAmount() {
        return EAmount;
    }

    public void setEAmount(Reading_History rh) {
         this.EAmount = rh.getConsumption();
        if (Total_Cost < 0) {
            throw new IllegalArgumentException("Total_Cost can't be negative number");
        }

    }

   

   
    
    
}
