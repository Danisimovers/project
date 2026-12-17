package sfedu.danil;

import org.junit.jupiter.api.Test;
import sfedu.danil.dao.UserManyToManyDao;

public class UserManyToManyDaoTest {

    private final UserManyToManyDao dao = new UserManyToManyDao();

    @Test
    public void testQueryPerformance() {
        dao.getUserCompetitionSummaryHQL();

        dao.getUserCompetitionSummaryNative();

        dao.getUserCompetitionSummaryCriteria();
    }
}
