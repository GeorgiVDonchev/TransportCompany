import javax.persistence.*;
import javax.validation.constraints.*;
import java.util.Comparator;
import java.util.Set;
@Entity
@Table(name="Drivers")
public class Driver {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    @NotNull(message = "Qualification cannt be null!")
    @OneToOne
    private AutomobilesType qualification;
    @NotBlank(message = "Driver's name cannot be blank!")
    @Size(max = 20, message = "Driver's name has to be with up to 20 characters!")
    @Pattern(regexp = "^([A-Z]).*", message = "Driver's name has to start with capital letter!")
private String name;

    @Column(name="salary", nullable = false)
    private double salary=0;
    @Column(name = "numberOfFreights",nullable = false)
    private int numberOfFreightsByDriver;
@ManyToOne(fetch=FetchType.LAZY)
private TransportCompany transportCompany;
@OneToMany(mappedBy = "driver")
private Set<Freight> freightSet;
@ManyToOne
private Obligations obligations;
    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public Driver(AutomobilesType qualification, String name, TransportCompany transportCompany, Set<Freight> freightSet) {
        this.qualification = qualification;
        this.name = name;
        this.transportCompany = transportCompany;
        this.freightSet = freightSet;
    }

    public Driver(AutomobilesType qualification, String name, Set<Freight> freightSet) {
        this.qualification = qualification;
        this.name = name;
        this.freightSet = freightSet;
    }



    public Driver(AutomobilesType qualification, Set<Freight> freightSet) {
        this.qualification = qualification;
        this.freightSet = freightSet;
    }


public Freight getFreightAt(int index)
{
    Freight freight1 = null;
    int i=0;
    for(Freight freight:freightSet)
    {
        if(i==index)
        {
            freight1=freight;
            break;
        }
        else i++;
    }
    return freight1;
}
public void setFreightPrices()
{
    for (Freight freight:freightSet)
    {
        freight.setPrice(this.qualification.getWeight()*freight.getPricePerKg()*freight.getFreightType().getMultiplier());
        System.out.println(freight.getPrice());
    }
}

    public TransportCompany getTransportCompany() {
        return transportCompany;
    }

    public Obligations getObligations() {
        return obligations;
    }

    public void setObligations(Obligations obligations) {
        this.obligations = obligations;
    }

    public void setTransportCompany(TransportCompany transportCompany) {
        this.transportCompany = transportCompany;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    /*public double getFreightPrice()
        {
            double sum=0;
            for (Freight freight:freightSet)
            {
                sum+=this.qualification.getWeight()*freight.getPricePerKg();
            }
            return sum;
        }*/
    public double calculateSalary()
{
    salary=0;
    for(Freight freight : freightSet)
    {

        this.salary=this.salary+(freight.getPrice()*0.1);

    }

    return this.salary;
}
public double getFreightsTotalPrice()
{
    double sum=0;
    for(Freight freight:freightSet)
    {
        sum+=freight.getPrice();
    }
    return sum;
}

    public int getNumberOfFreightsByDriver() {
        numberOfFreightsByDriver=freightSet.size();
        return numberOfFreightsByDriver;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }



    public AutomobilesType getQualification() {
        return qualification;
    }

    public void setQualification(AutomobilesType qualification) {
        this.qualification = qualification;
    }
public static Comparator comparatorByQualification=new Comparator<Driver>() {
    @Override
    public int compare(Driver d1, Driver d2) {
        return d1.getQualification().automobilesTypeCompareTo((d2.getQualification()));
    }
};
    public static Comparator comparatorBySalary=new Comparator<Driver>() {
        @Override
        public int compare(Driver d1, Driver d2) {
           if(d1.getSalary()>d2.getSalary()) return 1;
           else if(d1.getSalary()<d2.getSalary()) return -1;
           else return 0;
        }
    };

    @Override
    public String toString() {
        return "Driver{" +
                "id=" + id +
                ", qualification=" + qualification +
                ", name='" + name + '\'' +
                ", salary=" + salary +
                ", numberOfFreightsByDriver=" + numberOfFreightsByDriver +


                '}';
    }
}
