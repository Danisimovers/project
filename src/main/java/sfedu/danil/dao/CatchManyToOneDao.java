package sfedu.danil.dao;

import sfedu.danil.models.mappedManytoOne.CatchManyToOne;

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

import static sfedu.danil.Constants.HQL_MANY_TO_ONE;
import static sfedu.danil.Constants.NatSQL_MANY_TO_ONE;

public class CatchManyToOneDao {
    private static final Logger logger = LogManager.getLogger(CatchManyToOneDao.class);
    private final EntityManagerFactory emf = Persistence.createEntityManagerFactory("default");

    public List<CatchManyToOne> getAllCatchesHQL() {
        EntityManager em = emf.createEntityManager();
        long startTime = System.nanoTime();

        List<CatchManyToOne> result = em.createQuery(HQL_MANY_TO_ONE, CatchManyToOne.class).getResultList();

        long endTime = System.nanoTime();
        logger.info("HQL запрос выполнен за {} мс", (endTime - startTime) / 1_000_000);
        em.close();
        return result;
    }

    public List<CatchManyToOne> getAllCatchesNativeSQL() {
        EntityManager em = emf.createEntityManager();
        long startTime = System.nanoTime();

           Query query = em.createNativeQuery(NatSQL_MANY_TO_ONE, CatchManyToOne.class);
        List<CatchManyToOne> result = query.getResultList();

        long endTime = System.nanoTime();
        logger.info("Native SQL запрос выполнен за {} мс", (endTime - startTime) / 1_000_000);
        em.close();
        return result;
    }

    public List<CatchManyToOne> getAllCatchesCriteria() {
        EntityManager em = emf.createEntityManager();
        long startTime = System.nanoTime();

        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<CatchManyToOne> cq = cb.createQuery(CatchManyToOne.class);
        Root<CatchManyToOne> catchRoot = cq.from(CatchManyToOne.class);
        cq.select(catchRoot);
        List<CatchManyToOne> result = em.createQuery(cq).getResultList();

        long endTime = System.nanoTime();
        logger.info("Criteria API запрос выполнен за {} мс", (endTime - startTime) / 1_000_000);
        em.close();
        return result;
    }
}
