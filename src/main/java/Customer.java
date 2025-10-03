import javax.persistence.*;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Positive;
import javax.validation.constraints.Size;
import java.util.Set;

@Entity
@Table(name = "Customer")
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @NotBlank(message = "Customer's name cannot be blank!")
    @Size(max = 20, message = "Customer's name has to be with up to 20 characters!")
    @Pattern(regexp = "^([A-Z]).*", message = "Customer's name has to start with capital letter!")
    @Column(name = "Name", nullable = false)
    private String name;
    @Positive
    @Column(name = "Budget",nullable = false)
    private double budget;
    @OneToOne(mappedBy = "customer")
    private Freight freight;
    @ManyToOne(fetch=FetchType.LAZY)
    private Obligations obligations;
    @ManyToMany(fetch=FetchType.LAZY)
    private Set<TransportCompany> transportCompanySet;

    public Customer() {
    }

    public Customer(String name, double budget) {
        this.name = name;
        this.budget = budget;
    }

    public Obligations getObligations() {
        return obligations;
    }

    public void setObligations(Obligations obligations) {
        this.obligations = obligations;
    }

    public Customer(String name, double budget, Freight freight, Set<TransportCompany> transportCompanySet) {
        this.name = name;
        this.budget = budget;
        this.freight = freight;
        this.transportCompanySet = transportCompanySet;
    }

    public Set<TransportCompany> getTransportCompanySet() {
        return transportCompanySet;
    }

    public void setTransportCompanySet(Set<TransportCompany> transportCompanySet) {
        this.transportCompanySet = transportCompanySet;
    }

    public Customer(String name, double budget, Freight freight) {
        this.name = name;
        this.budget = budget;
        this.freight = freight;
    }

    public Freight getFreight() {
        return freight;
    }

    public void setFreight(Freight freight) {
        this.freight = freight;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getBudget() {
        return budget;
    }

    public void setBudget(double budget) {
        this.budget = budget;
    }

    @Override
    public String toString() {
        return "Customer{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", budget=" + budget +
                ", freight=" + freight +

                '}';
    }
}
