package stuscore.model;

/**
 * 班级实体类（class是Java的保留字，故在可能导致冲突之处用classroom替代）
 */
public class Classroom
{
    private int id;

    private String college;

    private String grade;

    private String classroom;

    public int getId()
    {
        return id;
    }

    public void setId(int id)
    {
        this.id = id;
    }

    public String getCollege()
    {
        return college;
    }

    public void setCollege(String college)
    {
        this.college = college;
    }

    public String getGrade()
    {
        return grade;
    }

    public void setGrade(String grade)
    {
        this.grade = grade;
    }

    public String getClassroom()
    {
        return classroom;
    }

    public void setClassroom(String classroom)
    {
        this.classroom = classroom;
    }

    /**
     * 学院 + 年级 + 班级，用于列表和下拉框展示
     */
    public String getDisplayName()
    {
        return college + grade + classroom;
    }
}
