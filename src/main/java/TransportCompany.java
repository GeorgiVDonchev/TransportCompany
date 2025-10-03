import javax.persistence.*;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;
import java.util.Comparator;
import java.util.Set;

@Entity
@Table(name="TransportCompany")
public class TransportCompany {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    @NotBlank(message = "Transport Company's name cannot be blank!")
    @Size(max = 20, message = "Transport Company's name has to be with up to 20 characters!")
    @Pattern(regexp = "^([A-Z]).*", message = "Transport Company's name has to start with capital letter!")
    @Column(name = "Name")
    private String name;
//@Column(name = "income",nullable = false)
private double income=0;
    @OneToMany(mappedBy = "transportCompany")
    private Set<Freight> freightSet;
    @ManyToMany(mappedBy = "transportCompanySet")
    private Set<AutomobilesType> automobilesTypeList;
   @OneToMany(mappedBy = "transportCompany")
    private Set<Driver> driverSet;
   @ManyToMany(mappedBy = "transportCompanySet")
   private Set<Customer> customerSet;

    public TransportCompany() {
    }

    public TransportCompany(String name, Set<Freight> freightSet, Set<AutomobilesType> automobilesTypeList, Set<Driver> driverSet) {
        this.name = name;

        this.freightSet = freightSet;
        this.automobilesTypeList = automobilesTypeList;
        this.driverSet = driverSet;
    }

    public TransportCompany(String name, Set<Freight> freightSet, Set<AutomobilesType> automobilesTypeList, Set<Driver> driverSet, Set<Customer> customerSet) {
        this.name = name;
        this.freightSet = freightSet;
        this.automobilesTypeList = automobilesTypeList;
        this.driverSet = driverSet;
        this.customerSet = customerSet;
    }

    public TransportCompany(String name, Set<AutomobilesType> automobilesTypeList) {
        this.name = name;
        this.automobilesTypeList = automobilesTypeList;
    }

    public Set<Driver> getDriverSet() {
        return driverSet;
    }

    public void setDriverSet(Set<Driver> driverSet) {
        this.driverSet = driverSet;
    }

    public Set<Customer> getCustomerSet() {
        return customerSet;
    }

    public void setCustomerSet(Set<Customer> customerSet) {
        this.customerSet = customerSet;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }
public int getNumberOfFreights()
{
    int i=0;
    for(Driver driver: driverSet)
    {
        for(Freight freight:freightSet)
        {
            i++;
        }
    }
    return i;

}
public double calculateIncome()
{
    double salaries=0;
    for (Driver driver:driverSet)
    {
        income+=driver.getFreightsTotalPrice();
    }

    for(Driver driver:driverSet)
    {
        driver.calculateSalary();
        salaries+=driver.getSalary();
    }
    this.income -= salaries;
    return this.income;

}

    public double getIncome() {
        return income;
    }

    public void setIncome(double income) {
        this.income = income;
    }

    public Set<Freight> getFreightSet() {
        return freightSet;
    }

    public void setFreightSet(Set<Freight> freightSet) {
        this.freightSet = freightSet;
    }

    public Set<AutomobilesType> getAutomobilesTypeList() {
        return automobilesTypeList;
    }

    public void setAutomobilesTypeList(Set<AutomobilesType> automobilesTypeList) {
        this.automobilesTypeList = automobilesTypeList;
    }





    public Set<Driver> getDriver() {
        return driverSet;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDriver(Set<Driver> driver) {
        this.driverSet = driver;
    }
    public int NumberOfFreights()
    {
        return this.freightSet.size();

    }
public static Comparator comparatorByName=new Comparator<TransportCompany>() {
    @Override
    public int compare(TransportCompany t1, TransportCompany t2) {
        return t1.getName().compareTo(t2.getName());
    }
};
public static Comparator comparatorByIncome= new Comparator<TransportCompany>() {
    @Override
    public int compare(TransportCompany tc1, TransportCompany tc2) {
        if(tc1.getIncome()>tc2.getIncome()) return 1;
        else if(tc1.getIncome()<tc2.getIncome()) return -1;
        else return 0;
    }
};
    @Override
    public String toString() {
        return "TransportCompany{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", income=" + income +

                '}';
    }
}
