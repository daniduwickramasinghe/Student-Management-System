package model;

public class PostgraduateStudent extends Student implements FeeCalculable{

    private double researchFee;

    public PostgraduateStudent (String StudentID,String name,double baseFee,double researchFee) throws InvalidStudentException{
        super(StudentID,name,baseFee);
        if(researchFee<0){
            throw new InvalidStudentException("Research Fee cannot be Negative");
        }
        this.researchFee = researchFee;
    }

    public double getResearchFee() {
        return researchFee;
    }

    @Override
    public double calculateTotalFee() throws InvalidStudentException {
        return getBaseFee() + researchFee;
    }

    @Override
    public String getAdditionalDetails() {
        return "Research: $" + researchFee;
    }
}
