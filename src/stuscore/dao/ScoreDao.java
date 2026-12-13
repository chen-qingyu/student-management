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
        String sql = "INSERT INTO score (exam_id, student_id, score) VALUES (?, ?, ?)";

        add(sql, score.getExamId(), score.getStudentId(), score.getScore());
    }

    public void update(Score score)
    {
        String sql = "UPDATE score SET score = ? WHERE exam_id = ? AND student_id = ?";

        update(sql, score.getScore(), score.getExamId(), score.getStudentId());
    }

    public void delete(Score score)
    {
        String sql = "DELETE FROM score WHERE exam_id = ? AND student_id = ?";

        delete(sql, score.getExamId(), score.getStudentId());
    }

    public Score qryScore(int sId, int eId)
    {
        String sql = "SELECT exam_id, student_id, score FROM score WHERE exam_id = ? AND student_id = ?";

        ResultSet rs = query(sql, eId, sId);

        Score score = null;

        try
        {
            if (rs.next())
            {
                score = new Score();

                score.setExamId(rs.getInt("exam_id"));
                score.setStudentId(rs.getInt("student_id"));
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
