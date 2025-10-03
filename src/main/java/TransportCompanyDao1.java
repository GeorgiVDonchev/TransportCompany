import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.Set;

public class TransportCompanyDao1 {
    public static void saveTransportCompany(TransportCompany transportCompany )
    {
        try(Session session = SessionFactoryUtil.getSessionFactory().openSession())
        {
            Transaction transaction = session.beginTransaction();
            session.save(transportCompany);
            transaction.commit();
        }
    }
    public static void saveCompanies(Set<TransportCompany> transportCompanySet) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();
            transportCompanySet.stream().forEach((com) -> session.save(com));
            transaction.commit();
        }
    }

    /*public static Set<TransportCompany> readCompanies() {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            return session.createQuery("SELECT a FROM Company a", TransportCompany.class).getResultList();
        }
    }*/
 public static void deleteCompany(TransportCompany transportCompany)
 {
     try(Session session = SessionFactoryUtil.getSessionFactory().openSession())
     {
         Transaction transaction = session.beginTransaction();
         session.delete(transportCompany);
         transaction.commit();
     }
 }
    public static TransportCompany  getCompany(long id)
    {
        TransportCompany transportCompany;
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();
            transportCompany = session.get(TransportCompany.class, id);
            transaction.commit();
        }
        return transportCompany;
    }
    public static void saveOrUpdateTransportCompany(TransportCompany transportCompany )
    {
        try(Session session = SessionFactoryUtil.getSessionFactory().openSession())
        {
            Transaction transaction = session.beginTransaction();
            session.saveOrUpdate(transportCompany);
            transaction.commit();
        }
    }

}
