package Electric_Bill_project;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "Customer")
public class Customer{
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Integer Customer_id;

@Column(nullable = false,length = 120)
private String Fname;

@Column(length = 120)
private String Mname;

@Column(nullable = false,length = 120)
private String Lname;

    public Customer( String Fname, String Mname, String Lname) {
        this.Fname = Fname;
        this.Mname = Mname;
        this.Lname = Lname;
    }

    public Customer() {
    }




@OneToMany(mappedBy = "customer", cascade = CascadeType.ALL, orphanRemoval = true)
private List<Place> places  = new ArrayList<>();
@OneToMany(mappedBy = "customer", cascade = CascadeType.ALL, orphanRemoval = true)
private List<Phone_number> phoneNumbers  = new ArrayList<>();
 @OneToMany(mappedBy = "customer", cascade = CascadeType.ALL, orphanRemoval = true)
private List<Meter> meters  = new ArrayList<>();

@OneToMany(mappedBy = "customer", cascade = CascadeType.ALL, orphanRemoval = true)
private List<Bill> bills  = new ArrayList<>();


    public List<Meter> getMeters() {
        return meters;
    }

    public void setMeters(List<Meter> meters) {
        this.meters = meters;
    }


 


    public Integer getCustomer_id() {
        return Customer_id;
    }

    public void setCustomer_id(Integer Customer_id) {
        this.Customer_id = Customer_id;
    }

    public String getFname() {
        return Fname;
    }

    public void setFname(String Fname) {
        this.Fname = Fname;
    }

    public String getMname() {
        return Mname;
    }

    public void setMname(String Mname) {
        this.Mname = Mname;
    }

    public String getLname() {
        return Lname;
    }

    public void setLname(String Lname) {
        this.Lname = Lname;
    }

    public List<Place> getPlaces() {
        return places;
    }

    public void setPlaces(List<Place> places) {
        this.places = places;
    }

    public List<Phone_number> getPhoneNumbers() {
        return phoneNumbers;
    }

    public void setPhoneNumbers(List<Phone_number> phoneNumbers) {
        this.phoneNumbers = phoneNumbers;
    }

}

