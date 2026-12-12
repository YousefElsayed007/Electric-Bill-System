
package Electric_Bill_project;

/**
 *
 * @author Admin
 */
import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;
@Entity
@Table(name="Meter")
public class Meter {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private long Meter_id;
    
    @Column(name="Meter_Type",nullable=false,length=40)
    private String Meter_type;
    
    @Column (name="status",nullable=false,length=20)
    private String status;
     @OneToMany(mappedBy = "meter", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Reading_History> readingHistories = new ArrayList<>();
     
     @OneToMany(mappedBy = "meter", cascade = CascadeType.ALL)
private List<Bill> bills = new ArrayList<>();

     @ManyToOne
@JoinColumn(name = "Customer_Id", nullable = false)
private Customer customer;

    public Meter(String Meter_type, String status, Customer customer) {
        this.Meter_type = Meter_type;
        this.status = status;
        this.customer = customer;
    }
     
    public Meter() {
}

public Customer getCustomer() { return customer; }
public void setCustomer(Customer customer) { this.customer = customer; }
     
     
     
public void addBill(Bill bill) {
    bills.add(bill);
    bill.setMeter(this);
}

public List<Bill> getBills() { return bills; }
public void setBills(List<Bill> bills) { this.bills = bills; 
}

    public long getMeter_id() {
        return Meter_id;
    }

    public String getMeter_type() {
        return Meter_type;
    }

    public String getStatus() {
        return status;
    }

    public List<Reading_History> getReadingHistories() {
        return readingHistories;
    }

    public void setMeter_id(long Meter_id) {
        this.Meter_id = Meter_id;
    }

    public void setMeter_type(String Meter_type) {
        this.Meter_type = Meter_type;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setReadingHistories(List<Reading_History> readingHistories) {
        this.readingHistories = readingHistories;
    }





}
    

