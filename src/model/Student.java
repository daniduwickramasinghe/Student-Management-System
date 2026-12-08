package model;

public abstract class Student {
    private String studentId;
    private String name;
    private double baseFee;

    public Student(String studentId, String name, double baseFee) throws InvalidStudentException{
        if(studentId == null){
            throw new InvalidStudentException("Student ID cannot be blank");
        }
        if(name == null){
            throw new InvalidStudentException("Student name cannot be blank");
        }

        this.studentId = studentId;
        this.name = name;
        setBaseFee(baseFee);

    }

    public void setBaseFee(double baseFee) throws InvalidStudentException {
        if(baseFee<=0){
            throw new InvalidStudentException("Base fee should be a positive value");
        }
        this.baseFee = baseFee;
    }

    public double getBaseFee() {
        return baseFee;
    }

    public String getStudentId() {
        return studentId;
    }

    public String getName() {
        return name;
    }

    public abstract String getAdditionalDetails();

}
