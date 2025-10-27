package printgrades;

public class PrintGrades {
    public static void main(String[] args) {
        System.out.println("All grade names using enum:");
        
        Grades grades = new Grades();
        
        // Print all grades using enum
        for (GradeCode code : GradeCode.values()) {
            grades.gradeDetail(code);
        }
    }
}