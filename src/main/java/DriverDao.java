import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.Set;

public class DriverDao {
    public static void saveDriver(Driver driver)
    {
        try(Session session = SessionFactoryUtil.getSessionFactory().openSession())
        {
            Transaction transaction=session.beginTransaction();
            session.save(driver);
            transaction.commit();
        }
    }
    public static void saveDrivers(Set<Driver> driverList) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();
            driverList.stream().forEach((com) -> session.save(com));
            transaction.commit();
        }
    }
    public static void deleteDriver(Driver driver)
    {
        try(Session session = SessionFactoryUtil.getSessionFactory().openSession())
        {
            Transaction transaction = session.beginTransaction();
            session.delete(driver);
            transaction.commit();
        }
    }
    public static void getDriver(Driver driver)
    {
        try(Session session = SessionFactoryUtil.getSessionFactory().openSession())
        {
            Transaction transaction = session.beginTransaction();
            session.delete(driver);
            transaction.commit();
        }
    }
    public static void saveOrUpdateDriver(Driver driver )
    {
        try(Session session = SessionFactoryUtil.getSessionFactory().openSession())
        {
            Transaction transaction = session.beginTransaction();
            session.saveOrUpdate(driver);
            transaction.commit();
        }
    }
}
