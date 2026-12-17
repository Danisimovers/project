package sfedu.danil;

import org.junit.jupiter.api.Test;
import sfedu.danil.dao.CatchManyToOneDao;


public class CatchManyToOneDaoTest {

    private final CatchManyToOneDao dao = new CatchManyToOneDao();

    @Test
    public void testQueryPerformance() {
        dao.getAllCatchesHQL();

        dao.getAllCatchesNativeSQL();

        dao.getAllCatchesCriteria();
    }
}
