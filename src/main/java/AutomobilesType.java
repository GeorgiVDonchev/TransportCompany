

import javax.persistence.*;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Positive;
import javax.validation.constraints.Size;
import java.util.Set;

@Entity
@Table(name = "AutomobileType")
public class AutomobilesType {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Positive
    @Column(name = "weight",nullable = false)
    private double weight;
    @NotBlank(message = "AutomobileType's name cannot be blank!")
    @Size(max = 20, message = "AutomobileType's name has to be with up to 20 characters!")
    @Pattern(regexp = "^([A-Z]).*", message = "AutomobileType's name has to start with capital letter!")
    @Column(name = "name",nullable = false)
    private String name;
    @ManyToMany
    private Set<TransportCompany> transportCompanySet;
@OneToOne
        private Driver driver;
    AutomobilesType(double weight) {
        this.weight = weight;
    }

    public AutomobilesType() {
    }

    public AutomobilesType(double weight, String name) {
        this.weight = weight;
        this.name = name;
    }

    public double getWeight() {
        return this.weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }


    public int automobilesTypeCompareTo(AutomobilesType  automobilesType) {
        return (this.name.compareTo(automobilesType.getName())) ;

    }

    public Driver getDriver() {
        return driver;
    }

    public Set<TransportCompany> getTransportCompanySet() {
        return transportCompanySet;
    }

    public void setTransportCompanySet(Set<TransportCompany> transportCompanySet) {
        this.transportCompanySet = transportCompanySet;
    }

    public void setDriver(Driver driver) {
        this.driver = driver;
    }
    //public static Comparator<AutomobilesType>

    @Override
    public String toString() {
        return "AutomobilesType{" +
                "id=" + id +
                ", weight=" + weight +
                ", name='" + name + '\'' +
                ", transportCompanySet=" + transportCompanySet +
                ", driver=" + driver +
                '}';
    }
}
