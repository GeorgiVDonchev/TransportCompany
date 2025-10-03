import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.Set;

public class FreightDao {
    public static void saveFreight(Freight freight)
    {
        try(Session session = SessionFactoryUtil.getSessionFactory().openSession())
        {
            Transaction transaction=session.beginTransaction();
            session.save(freight);
            transaction.commit();
        }
    }
    public static void saveFreights(Set<Freight> freightSet) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();
            freightSet.stream().forEach((com) -> session.save(com));
            transaction.commit();
        }
    }
    public static void deleteFreight(Freight freight)
    {
        try(Session session = SessionFactoryUtil.getSessionFactory().openSession())
        {
            Transaction transaction=session.beginTransaction();
            session.delete(freight);
            transaction.commit();
        }
    }
    public static void saveOrUpdateFreight(Freight freight)
    {
        try(Session session = SessionFactoryUtil.getSessionFactory().openSession())
        {
            Transaction transaction=session.beginTransaction();
            session.saveOrUpdate(freight);
            transaction.commit();
        }
    }
}
