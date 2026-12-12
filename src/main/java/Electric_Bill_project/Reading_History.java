/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Electric_Bill_project;

/**
 *
 * @author Admin
 */
import jakarta.persistence.*;
import java.util.Date;
import java.util.List;
import java.util.ArrayList;
@Entity
@Table(name="Reading_history")
public class Reading_History {
    
      @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
      private long Reading_id;
      @Column(name="Current_Reading")
private long current;
      @Column(name="previous_Reading")
private long previous;
      
       @Column(name="consumption")
private long consumption;
    
  @Column(name="Reading_Date")
  private Date reading_date;
  @ManyToOne
@JoinColumn(name = "meter_id", nullable = false)
private Meter meter;

    public Reading_History(long current, long previous, Date reading_date, Meter meter) {
        this.current = current;
        this.previous = previous;
        this.reading_date = reading_date;
        this.meter = meter;
    }
  
  public Reading_History() {
}
  

    public void setReading_id(long Reading_id) {
        this.Reading_id = Reading_id;
    }

    public void setCurrent(long current) {
        this.current = current;
    }

    public long getReading_id() {
        return Reading_id;
    }

    public long getCurrent() {
        return current;
    }

    public long getPrevious() {
        return previous;
    }

    public long getConsumption() {
        return consumption;
    }

    public Date getReading_date() {
        return reading_date;
    }

    public Meter getMeter() {
        return meter;
    }

    public void setPrevious(long previous) {
        this.previous = previous;
    }

    public void setConsumption( ) {
        this.consumption =this.current-this.previous ;
    }

    public void setReading_date(Date reading_date) {
        this.reading_date = reading_date;
    }

    public void setMeter(Meter meter) {
        this.meter = meter;
    }
   
 
    
}