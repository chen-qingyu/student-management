package stuscore.service;

import stuscore.dao.ScoreDao;
import stuscore.model.Score;

/**
 * 学生成绩业务层
 */
public class ScoreService
{
    private final ScoreDao scoreDao = new ScoreDao();

    public void add(Score score)
    {
        scoreDao.add(score);
    }

    public void update(Score score)
    {
        scoreDao.update(score);
    }

    public void delete(Score score)
    {
        scoreDao.delete(score);
    }

    public void editScore(String[] sIds, String[] scores, int eId)
    {
        for (int i = 0; i < sIds.length; i++)
        {
            int sId = Integer.parseInt(sIds[i]);

            boolean empty = scores[i] == null || scores[i].equals("");

            double score = empty ? 0 : Double.parseDouble(scores[i]);

            Score temp = getScore(sId, eId);

            if (temp == null)
            {
                if (empty)
                {
                    continue;
                }

                temp = new Score();
                temp.setExamId(eId);
                temp.setStudentId(sId);
                temp.setScore(score);

                scoreDao.add(temp);
            }
            else if (empty)
            {
                scoreDao.delete(temp);
            }
            else
            {
                temp.setScore(score);

                scoreDao.update(temp);
            }
        }

    }

    public Score getScore(int sId, int eId)
    {
        return scoreDao.qryScore(sId, eId);
    }

    public Score getOne(int id)
    {
        return null;
    }
}
