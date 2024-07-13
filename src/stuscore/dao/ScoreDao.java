package stuscore.dao;

import stuscore.model.Score;

import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * 学生成绩数据处理
 */
public class ScoreDao extends BaseDao
{
    public void add(Score score)
    {
        String sql = "INSERT INTO score (eid, sid, score) VALUES (?, ?, ?)";

        add(sql, score.getExamId(), score.getStudentId(), score.getScore());
    }

    public void update(Score score)
    {
        String sql = "UPDATE score SET score = ? WHERE eid = ? AND sid = ?";

        update(sql, score.getScore(), score.getExamId(), score.getStudentId());
    }

    public void delete(Score score)
    {
        String sql = "DELETE FROM score WHERE eid = ? AND sid = ?";

        delete(sql, score.getExamId(), score.getStudentId());
    }

    public Score qryOne(int id)
    {
        return null;
    }

    public Score qryScore(int sId, int eId)
    {
        String sql = "SELECT eid, sid, score FROM score WHERE eid = ? AND sid = ?";

        ResultSet rs = query(sql, eId, sId);

        Score score = null;

        try
        {
            while (rs.next())
            {
                score = new Score();
                score.setExamId(rs.getInt("eid"));
                score.setStudentId(rs.getInt("sid"));
                score.setScore(rs.getDouble("score"));
            }
        }
        catch (SQLException e)
        {
            e.printStackTrace();
        }

        return score;
    }
}
