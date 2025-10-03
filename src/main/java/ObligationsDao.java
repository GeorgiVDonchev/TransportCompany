import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.Set;

public class ObligationsDao {
    public static void saveObligation(Obligations obligations )
    {
        try(Session session = SessionFactoryUtil.getSessionFactory().openSession())
        {
            Transaction transaction = session.beginTransaction();
            session.save(obligations);
            transaction.commit();
        }
    }
    public static void saveObligations(Set<Obligations> obligationsSet) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();
            obligationsSet.stream().forEach((com) -> session.save(com));
            transaction.commit();
        }
    }

    /*public static Set<Obligations> readObligations() {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            return (Set<Obligations>) session.createQuery("SELECT a FROM Company a", Obligations.class).getResultList();
        }
    }*/
    public static void deleteObligations(Obligations obligations)
    {
        try(Session session = SessionFactoryUtil.getSessionFactory().openSession())
        {
            Transaction transaction = session.beginTransaction();
            session.delete(obligations);
            transaction.commit();
        }
    }
    public static void getObligationByName(String name)
    {
        try(Session session = SessionFactoryUtil.getSessionFactory().openSession())
        {
            Transaction transaction = session.beginTransaction();
            session.get(Obligations.class, name);
            transaction.commit();
        }
    }
    public static void saveOrUpdateObligation(Obligations obligations )
    {
        try(Session session = SessionFactoryUtil.getSessionFactory().openSession())
        {
            Transaction transaction = session.beginTransaction();
            session.saveOrUpdate(obligations);
            transaction.commit();
        }
    }
}
