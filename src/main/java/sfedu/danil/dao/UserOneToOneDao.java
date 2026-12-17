package sfedu.danil.dao;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import sfedu.danil.models.mappedOneToOne.UserOneToOne;
import jakarta.persistence.*;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.List;

import static sfedu.danil.Constants.HQL_ONE_TO_ONE;
import static sfedu.danil.Constants.NatSQL_ONE_TO_ONE;

public class UserOneToOneDao {
    private static final Logger logger = LogManager.getLogger(UserOneToOneDao.class);
    private final EntityManagerFactory emf = Persistence.createEntityManagerFactory("default");

    public List<UserOneToOne> getAllUsersHQL() {
        EntityManager em = emf.createEntityManager();
        long startTime = System.nanoTime();

        List<UserOneToOne> result = em.createQuery(HQL_ONE_TO_ONE, UserOneToOne.class).getResultList();

        long endTime = System.nanoTime();
        logger.info("HQL запрос выполнен за {} мс", (endTime - startTime) / 1_000_000);
        em.close();
        return result;
    }

    public List<UserOneToOne> getAllUsersNativeSQL() {
        EntityManager em = emf.createEntityManager();
        long startTime = System.nanoTime();

        Query query = em.createNativeQuery(NatSQL_ONE_TO_ONE, UserOneToOne.class);
        List<UserOneToOne> result = query.getResultList();

        long endTime = System.nanoTime();
        logger.info("Native SQL запрос выполнен за {} мс", (endTime - startTime) / 1_000_000);
        em.close();
        return result;
    }

    public List<UserOneToOne> getAllUsersCriteria() {
        EntityManager em = emf.createEntityManager();
        long startTime = System.nanoTime();

        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<UserOneToOne> cq = cb.createQuery(UserOneToOne.class);
        Root<UserOneToOne> userRoot = cq.from(UserOneToOne.class);
        cq.select(userRoot);
        List<UserOneToOne> result = em.createQuery(cq).getResultList();

        long endTime = System.nanoTime();
        logger.info("Criteria API запрос выполнен за {} мс", (endTime - startTime) / 1_000_000);
        em.close();
        return result;
    }
}
