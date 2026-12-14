package stuscore.service;

import stuscore.comm.Params;
import stuscore.dao.ScoreDao;
import stuscore.model.Score;

/**
 * 学生成绩业务层
 */
public class ScoreService
{
    private static final double MIN_SCORE = 0;

    private static final double MAX_SCORE = 100;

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

    /**
     * 批量保存成绩：空值表示删除，非法值（非数字或超出 0~100）忽略不改
     */
    public void editScore(String[] sIds, String[] scores, int eId)
    {
        if (sIds == null || scores == null || sIds.length != scores.length)
        {
            return;
        }

        for (int i = 0; i < sIds.length; i++)
        {
            Integer sId = Params.toInteger(sIds[i]);

            if (sId == null)
            {
                continue;
            }

            String raw = Params.toStr(scores[i]);

            boolean empty = raw.isEmpty();

            Double score = parse(raw);

            if (!empty && score == null)
            {
                // 非法分数：保持原值不动
                continue;
            }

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

    /**
     * 解析分数，非法或越界返回 null
     */
    private Double parse(String raw)
    {
        try
        {
            double value = Double.parseDouble(raw);

            if (value < MIN_SCORE || value > MAX_SCORE)
            {
                return null;
            }

            return value;
        }
        catch (NumberFormatException e)
        {
            return null;
        }
    }
}
