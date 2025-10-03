import javax.persistence.*;
import java.util.Set;

@Entity
@Table(name = "Obligations")
public class Obligations {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Column(name = "Paid_obligation",nullable = false)
    private  boolean isPaid=false;
    @OneToMany(mappedBy = "obligations")
    private Set<Customer> customerSet;
    @OneToMany(mappedBy = "obligations")
    private Set<Driver> driverSet;
    private double income=0;
    public Obligations() {
    }

    public Obligations(Set<Customer> customerSet, Set<Driver> driverSet) {
        this.customerSet = customerSet;
        this.driverSet = driverSet;
    }

    public int getId() {
        return id;
    }

    public boolean isPaid() {
        return isPaid;
    }


    public Set<Customer> getCustomerSet() {
        return customerSet;
    }

    public void setCustomerSet(Set<Customer> customerSet) {
        this.customerSet= customerSet;
    }

    public Set<Driver> getDriverSet() {
        return driverSet;
    }

    public void setDriverSet(Set<Driver> driverSet) {
        this.driverSet = driverSet;
    }
    public boolean checkIfObligationIsPaid()
    {
        for (Customer customer:customerSet)
        {int i=0;
            isPaid=false;
            for (Driver driver: driverSet)
            {


                 if(driver.getFreightAt(i)==(customer.getFreight()))
                 {
                     if(customer.getBudget()>customer.getFreight().getPrice())
                     {this.isPaid=true;
                     customer.setBudget(customer.getBudget()-customer.getFreight().getPrice());
                     driver.setSalary(driver.getSalary()+customer.getFreight().getPrice()*0.1);
                     System.out.println(driver.getSalary()+" "+customer.getBudget());}
                     income+=customer.getFreight().getPrice()-driver.getSalary();
                     System.out.println("gg "+ income);
                 }

                 i++;

            }

        }
System.out.println(income);
        return isPaid;
    }

    public double getIncome() {
        return income;
    }

    public void setIncome(double income) {
        this.income = income;
    }

}
