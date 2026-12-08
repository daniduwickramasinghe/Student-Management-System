package model;

public class UndergraduateStudent extends Student implements FeeCalculable {

    private int creditsRegistered;

    public UndergraduateStudent (String StudentID,String name,double baseFee,int creditsRegistered) throws InvalidStudentException {
        super(StudentID,name,baseFee);
        if(creditsRegistered <1 || creditsRegistered >24){
            throw new InvalidStudentException("Credits should be between 1 and 24");
        }
        this.creditsRegistered =creditsRegistered;
    }

    public int getCreditsRegistered() {
        return creditsRegistered;
    }

    @Override
    public double calculateTotalFee() throws InvalidStudentException {
        return getBaseFee() + (creditsRegistered*25.0);
    }

    @Override
    public String getAdditionalDetails() {
        return creditsRegistered + "credits";
    }
}
