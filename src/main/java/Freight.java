import javax.persistence.*;
import javax.validation.constraints.NotBlank;
import java.time.LocalDate;
import java.util.Comparator;

@Entity
@Table(name="Freights")
public class Freight {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    @NotBlank(message = "Starting point cannot be blank!")
    @Column(name = "StartingPoint", nullable = false)
    private String start_point;
    @NotBlank(message = "Ending point cannot be blank!")
    @Column(name = "EndingPoint", nullable = false)
    private String end_point;
    @Column(name = "StartingDate", nullable = false)

    private LocalDate dateOfStart;
    @Column(name = "EndingDate", nullable = false)

    private LocalDate dateOfEnd;
    @Column(name = "FreightType", nullable = false)
    private typeOfFreight freightType;
    @Column(name = "PricePerKg")
    private double pricePerKg;
    @Column(name = "Price", nullable = false)
    private double price;
    @ManyToOne(fetch=FetchType.LAZY)
private TransportCompany transportCompany;
    @ManyToOne(fetch=FetchType.LAZY)
    private Driver driver;
@OneToOne
private Customer customer;

    public Freight() {
    }

    public Freight(String start_point, String end_point, LocalDate dateOfStart, LocalDate dateOfEnd, typeOfFreight freightType) {
        this.start_point = start_point;
        this.end_point = end_point;
        this.dateOfStart = dateOfStart;
        this.dateOfEnd = dateOfEnd;
        this.freightType = freightType;
    }

    public Freight(String start_point, String end_point, LocalDate dateOfStart, LocalDate dateOfEnd, typeOfFreight freightType, double pricePerKg, double price) {
        this.start_point = start_point;
        this.end_point = end_point;
        this.dateOfStart = dateOfStart;
        this.dateOfEnd = dateOfEnd;
        this.freightType = freightType;
        this.pricePerKg = pricePerKg;
        this.price = price;
    }

    public Freight(String start_point, String end_point, LocalDate dateOfStart, LocalDate dateOfEnd, typeOfFreight freightType, double pricePerKg) {
        this.start_point = start_point;
        this.end_point = end_point;
        this.dateOfStart = dateOfStart;
        this.dateOfEnd = dateOfEnd;
        this.freightType = freightType;
        this.pricePerKg = pricePerKg;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getStart_point() {
        return start_point;
    }

    public void setStart_point(String start_point) {
        this.start_point = start_point;
    }

    public String getEnd_point() {
        return end_point;
    }

    public void setEnd_point(String end_point) {
        this.end_point = end_point;
    }

    public LocalDate getDateOfStart() {
        return dateOfStart;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public void setDateOfStart(LocalDate dateOfStart) {
        this.dateOfStart = dateOfStart;
    }


    public double getPricePerKg() {
        return pricePerKg;
    }

    public void setPricePerKg(double pricePerKg) {
        this.pricePerKg = pricePerKg;
    }

    public double getPrice() {
        return price;
    }

    public LocalDate getDateOfEnd() {
        return dateOfEnd;
    }

    public void setDateOfEnd(LocalDate dateOfEnd) {
        this.dateOfEnd = dateOfEnd;
    }

    public typeOfFreight getFreightType() {
        return freightType;
    }

    public void setFreightType(typeOfFreight freightType) {
        this.freightType = freightType;
    }

    public TransportCompany getTransportCompany() {
        return transportCompany;
    }

    public void setTransportCompany(TransportCompany transportCompany) {
        this.transportCompany = transportCompany;
    }

    public Driver getDriver() {
        return driver;
    }

    public void setDriver(Driver driver) {
        this.driver = driver;
    }


    public static Comparator comparatorByDestination=new Comparator<Freight>() {


        @Override
        public int compare(Freight f1, Freight f2) {
            return f1.end_point.compareTo(f2.end_point);
        }
    };

    @Override
    public String toString() {
        return "Freight{" +
                "id=" + id +
                ", start_point='" + start_point + '\'' +
                ", end_point='" + end_point + '\'' +
                ", dateOfStart=" + dateOfStart +
                ", dateOfEnd=" + dateOfEnd +
                ", pricePerKg=" + pricePerKg +
                ", price=" + price +

                '}';
    }
}
