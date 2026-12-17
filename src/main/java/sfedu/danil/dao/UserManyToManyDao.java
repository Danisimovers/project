package sfedu.danil.dao;

import sfedu.danil.models.mappedManyToMany.UserManyToMany;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.List;

import static sfedu.danil.Constants.HQL_MANY_TO_MANY;
import static sfedu.danil.Constants.NatSQL_MANY_TO_MANY;

public class UserManyToManyDao {
    private static final Logger logger = LogManager.getLogger(UserManyToManyDao.class);
    private final EntityManagerFactory emf = Persistence.createEntityManagerFactory("default");

    public List<Object[]> getUserCompetitionSummaryHQL() {
        EntityManager em = emf.createEntityManager();
        long startTime = System.nanoTime();

        List<Object[]> result = em.createQuery(HQL_MANY_TO_MANY, Object[].class).getResultList();

        long endTime = System.nanoTime();
        logger.info("HQL запрос выполнен за {} мс", (endTime - startTime) / 1_000_000);
        em.close();
        return result;
    }

    public List<Object[]> getUserCompetitionSummaryNative() {
        EntityManager em = emf.createEntityManager();
        long startTime = System.nanoTime();


        Query query = em.createNativeQuery(NatSQL_MANY_TO_MANY);
        List<Object[]> result = query.getResultList();

        long endTime = System.nanoTime();
        logger.info("Native SQL запрос выполнен за {} мс", (endTime - startTime) / 1_000_000);
        em.close();
        return result;
    }

    public List<Object[]> getUserCompetitionSummaryCriteria() {
        EntityManager em = emf.createEntityManager();
        long startTime = System.nanoTime();

        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Object[]> cq = cb.createQuery(Object[].class);
        Root<UserManyToMany> user = cq.from(UserManyToMany.class);

        cq.multiselect(user.get("name"), cb.size(user.get("competitions")));
        List<Object[]> result = em.createQuery(cq).getResultList();

        long endTime = System.nanoTime();
        logger.info("Criteria API запрос выполнен за {} мс", (endTime - startTime) / 1_000_000);
        em.close();
        return result;
    }
}
