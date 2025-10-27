package printgrades;

public class Grades {
    public void gradeDetail(GradeCode grade) {
        System.out.println(grade.getCode() + ": " + grade.getDescription());
    }
}