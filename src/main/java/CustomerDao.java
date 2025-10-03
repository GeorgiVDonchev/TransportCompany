import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.Set;

public class CustomerDao {
    public static void saveCustomer(Customer customer)
    {
        try(Session session = SessionFactoryUtil.getSessionFactory().openSession())
        {
            Transaction transaction=session.beginTransaction();
            session.save(customer);
            transaction.commit();
        }
    }
    public static void saveCustomers(Set<Customer> customerSet) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();
            customerSet.stream().forEach((com) -> session.save(com));
            transaction.commit();
        }
    }
    public static void deleteCustomer(Customer customer)
    {
        try(Session session = SessionFactoryUtil.getSessionFactory().openSession())
        {
            Transaction transaction = session.beginTransaction();
            session.delete(customer);
            transaction.commit();
        }
    }
    public static void getCustomer(String name)
    {
        try(Session session = SessionFactoryUtil.getSessionFactory().openSession())
        {
            Transaction transaction = session.beginTransaction();
            session.get(Customer.class, name);
            transaction.commit();
        }
    }
    public static void saveOrUpdateCustomer(Customer customer )
    {
        try(Session session = SessionFactoryUtil.getSessionFactory().openSession())
        {
            Transaction transaction = session.beginTransaction();
            session.saveOrUpdate(customer);
            transaction.commit();
        }
    }
}
