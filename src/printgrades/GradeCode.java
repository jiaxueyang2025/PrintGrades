package printgrades;

public enum GradeCode {
    A_PLUS("A+", "EXCELLENT"),
    A("A", "VERY GOOD"),
    B("B", "GOOD"),
    C("C", "SATISFACTORY");
    
    private String code;
    private String description;
    
    GradeCode(String code, String description) {
        this.code = code;
        this.description = description;
    }
    
    public String getDescription() {
        return description;
    }
    
    public String getCode() {
        return code;
    }
}