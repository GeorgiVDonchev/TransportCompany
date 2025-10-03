import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;
import java.util.TreeSet;

public class Main {

    public static void main(String[] args) {

        Freight freight1= new Freight("A","B", LocalDate.of(2020,04,20),LocalDate.of(2020,10,22),typeOfFreight.ITEMS,10);
        Freight freight2= new Freight("A","c", LocalDate.of(2021,07,10),LocalDate.of(2021,12,28),typeOfFreight.ITEMS,12);
        Freight freight3= new Freight("A","H", LocalDate.of(2022,07,10),LocalDate.of(2023,12,28),typeOfFreight.PEOPLE,15);
        Freight freight4= new Freight("A","Z", LocalDate.of(2015,02,8),LocalDate.of(2017,11,21),typeOfFreight.PEOPLE,13);

        Set<Freight> freightSet= new TreeSet<>(Freight.comparatorByDestination);
        Set<Freight> freightSet2= new TreeSet<>(Freight.comparatorByDestination);
        AutomobilesType automobilesType=new AutomobilesType(400,"Car");
        AutomobilesType automobilesType1=new AutomobilesType(700,"Bus");

        AutomobilesType automobilesType2=new AutomobilesType(900,"Truck");

        AutomobilesType automobilesType3=new AutomobilesType(1000,"Tank");
        Set<AutomobilesType> automobilesTypeList=new HashSet<>();
        automobilesTypeList.add(automobilesType);
        automobilesTypeList.add(automobilesType1);
        automobilesTypeList.add(automobilesType2);
        automobilesTypeList.add(automobilesType3);

        AutomobilesTypeDao.saveAutomobilesType(automobilesTypeList);
        freightSet.add(freight1);
        freightSet.add(freight2);
        FreightDao.saveFreights(freightSet);
        freightSet2.add(freight4);
        freightSet2.add(freight3);
        FreightDao.saveFreights(freightSet2);

        TransportCompany transportCompany=new TransportCompany("Company 33",automobilesTypeList);
        TransportCompanyDao1.saveTransportCompany(transportCompany);
        Driver driver3=new Driver(automobilesType,"Driver 3",transportCompany,freightSet);
        Driver driver=new Driver(automobilesType1,"Driver ",transportCompany,freightSet);
        Driver driver1= new Driver(automobilesType3,"Driver 1",transportCompany,freightSet);

        Customer customer=new Customer("Customer 1", 30000, freight1);
        Customer customer1=new Customer("Customer 2", 20000, freight2);
        Set<Customer> customerSet=new HashSet<>();
        customerSet.add(customer);
        customerSet.add(customer1);
        CustomerDao.saveCustomers(customerSet);
        Set<Driver> driverSet=new TreeSet<>(Driver.comparatorByQualification.thenComparing(Driver.comparatorBySalary));
        driverSet.add(driver3);
        driverSet.add(driver1);
        driverSet.add(driver);
        for (Driver d: driverSet)
        {
            d.setFreightPrices();
        }
        transportCompany.setDriverSet(driverSet);
        transportCompany.setCustomerSet(customerSet);

        Obligations obligations=new Obligations(customerSet,driverSet);
        obligations.checkIfObligationIsPaid();
        ObligationsDao.saveObligation(obligations);
        transportCompany.setIncome(obligations.getIncome());
        TransportCompanyDao1.saveOrUpdateTransportCompany(transportCompany);
        DriverDao.saveDrivers(driverSet);
        Driver driver4= new Driver(automobilesType3,"Driver 4",freightSet2);
        Driver driver2=new Driver(automobilesType2,"Driver 2",freightSet);
        Set<Driver> driverSet1=new HashSet<>();
        driverSet1.add(driver4);
        DriverDao.saveDriver(driver4);
        driverSet1.add(driver2);
        driver4.setFreightPrices();
        Customer customer2=new Customer("Customer 3",40000,freight3);
        CustomerDao.saveCustomer(customer2);
        Set<Customer> customerSet1=new HashSet<>();
        customerSet1.add(customer2);
        customerSet1.add(customer);
        Obligations obligations1=new Obligations(customerSet1,driverSet1);
        obligations1.checkIfObligationIsPaid();

        ObligationsDao.saveObligation(obligations1);
        Set<TransportCompany> transportCompanySet=new TreeSet<>(TransportCompany.comparatorByName.thenComparing(TransportCompany.comparatorByIncome));
        TransportCompany transportCompany11=new TransportCompany("Company 1",freightSet,automobilesTypeList,driverSet,customerSet);
        TransportCompany transportCompany2=new TransportCompany("Company 2",freightSet2,automobilesTypeList,driverSet1,customerSet1);
        transportCompany11.setIncome(obligations.getIncome());
        transportCompany2.setIncome(obligations1.getIncome());
        transportCompanySet.add(transportCompany11);

        transportCompanySet.add(transportCompany2);
        driver.setTransportCompany(transportCompany2);
        driver4.setTransportCompany(transportCompany11);
        driver2.setTransportCompany(transportCompany11);
        driver.setObligations(obligations);
        driver3.setObligations(obligations);
        driver1.setObligations(obligations);
        driver2.setObligations(obligations1);
        driver4.setObligations(obligations1);

        TransportCompanyDao1.saveCompanies(transportCompanySet);
        for(Driver dr:driverSet)
        {
            dr.getNumberOfFreightsByDriver();
            DriverDao.saveOrUpdateDriver(dr);
        }
        for(Driver dr:driverSet1)
        {
            dr.getNumberOfFreightsByDriver();
            DriverDao.saveOrUpdateDriver(dr);
        }
        freight1.setTransportCompany(transportCompany11);
        freight2.setTransportCompany(transportCompany11);
        freight3.setTransportCompany(transportCompany2);
        freight4.setTransportCompany(transportCompany2);
        freight1.setDriver(driver1);
        freight2.setDriver(driver1);
        freight3.setDriver(driver);
        freight4.setDriver(driver);
        freight1.setCustomer(customer1);
        freight2.setCustomer(customer2);
        for(Freight freight:freightSet)
        {
            FreightDao.saveOrUpdateFreight(freight);
        }
        for(Freight freight:freightSet2)
        {
            FreightDao.saveOrUpdateFreight(freight);
        }
        customer.setTransportCompanySet(transportCompanySet);


        customer1.setTransportCompanySet(transportCompanySet);
        customer2.setTransportCompanySet(transportCompanySet);

        CustomerDao.saveOrUpdateCustomer(customer);
        automobilesType.setDriver(driver3);
        automobilesType1.setDriver(driver);
        //automobilesType2.setDriver();
        automobilesType3.setDriver(driver4);
        automobilesType3.setDriver(driver1);
        for(AutomobilesType au:automobilesTypeList)
        {
            AutomobilesTypeDao.saveOrUpdateAutomobileType(au);
        }
        customer.setObligations(obligations);
        customer1.setObligations(obligations);
        customer2.setObligations(obligations1);
        for(Customer cus:customerSet)
        {
            CustomerDao.saveOrUpdateCustomer(cus);
        }
        for(Customer cus:customerSet1)
        {
            CustomerDao.saveOrUpdateCustomer(cus);
        }
        automobilesType1.setTransportCompanySet(transportCompanySet);

        automobilesType2.setTransportCompanySet(transportCompanySet);
        automobilesType3.setTransportCompanySet(transportCompanySet);
        automobilesType.setTransportCompanySet(transportCompanySet);
        for(AutomobilesType au:automobilesTypeList)
        {
            AutomobilesTypeDao.saveOrUpdateAutomobileType(au);
        }
        System.out.println(TransportCompanyDao1.getCompany(190));
        try {
            File myObj = new File("filename.txt");
            if (myObj.createNewFile()) {
                System.out.println("File created: " + myObj.getName());
            } else {
                System.out.println("File already exists.");
            }
        } catch (IOException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }
        try {
            FileWriter myWriter = new FileWriter("filename.txt");
            myWriter.write(String.valueOf(freightSet));
            myWriter.write(String.valueOf(freightSet2));
            myWriter.close();
            System.out.println("Successfully wrote to the file.");
        } catch (IOException e) {
            System.out.println("Error!");
            e.printStackTrace();
        }
        try {
            File myObj = new File("filename.txt");
            Scanner myReader = new Scanner(myObj);
            while (myReader.hasNextLine()) {
                String data = myReader.nextLine();
                System.out.println(data);
            }
            myReader.close();
        } catch (FileNotFoundException e) {
            System.out.println("Error!");
            e.printStackTrace();
        }
    }

}
