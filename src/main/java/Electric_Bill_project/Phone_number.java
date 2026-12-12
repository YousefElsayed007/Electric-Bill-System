package Electric_Bill_project;

import jakarta.persistence.*;
import org.hibernate.annotations.Check;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;


@Entity
@Table(name="Phone_number")
@IdClass(PhoneNumberId.class)
public class Phone_number {
    @Id
    @Column(name = "Pnumber",length = 11, nullable = false)
    @Check(constraints = "LENGTH(Pnumber) = 11")
    private String Pnumber; 
    
    @Id
    @ManyToOne
    @JoinColumn(name = "Customer_Id",nullable = false)
    @OnDelete(action =OnDeleteAction.CASCADE)
    private Customer customer;
    
    public Phone_number(){
    }

    public Phone_number(String Pnumber, Customer customer) {
        this.Pnumber = Pnumber;
        this.customer = customer;
    }

    public String getPnumber() {
        return Pnumber;
    }

    public void setPnumber(String Pnumber) {
        this.Pnumber = Pnumber;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }
    
    
}
