import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.Set;

public class AutomobilesTypeDao {
    public static void saveAutomobileType(AutomobilesType automobilesType)
    {
        try(Session session = SessionFactoryUtil.getSessionFactory().openSession())
        {
            Transaction transaction=session.beginTransaction();
            session.save(automobilesType);
            transaction.commit();
        }
    }
    public static void saveAutomobilesType(Set<AutomobilesType> automobilesTypeList) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();
            automobilesTypeList.stream().forEach((com) -> session.save(com));
            transaction.commit();
        }
    }
    public static void deleteAutomobileType(AutomobilesType automobilesType)
    {
        try(Session session = SessionFactoryUtil.getSessionFactory().openSession())
        {
            Transaction transaction=session.beginTransaction();
            session.delete(automobilesType);
            transaction.commit();
        }
    }
    public static void saveOrUpdateAutomobileType(AutomobilesType automobilesType)
    {
        try(Session session = SessionFactoryUtil.getSessionFactory().openSession())
        {
            Transaction transaction=session.beginTransaction();
            session.saveOrUpdate(automobilesType);
            transaction.commit();
        }
    }
}
