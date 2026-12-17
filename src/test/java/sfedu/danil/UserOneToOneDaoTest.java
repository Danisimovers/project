package sfedu.danil;

import org.junit.jupiter.api.Test;
import sfedu.danil.dao.UserOneToOneDao;

public class UserOneToOneDaoTest {

    private final UserOneToOneDao dao = new UserOneToOneDao();

    @Test
    public void testQueryPerformance() {
        dao.getAllUsersHQL();
        dao.getAllUsersNativeSQL();
        dao.getAllUsersCriteria();
    }
}
