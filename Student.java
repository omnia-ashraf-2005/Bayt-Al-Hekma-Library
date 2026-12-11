public class Student extends Member{
    private int grade;

    public Student(int membershipid, String name,int grade) {
        super(membershipid, name, "student", 3);
        if(grade<1 || grade>12){
            throw new
                    IllegalArgumentException("grade must be between 1 to 12");}
        this.grade=grade;
    }

    @Override
    public String getExstraDetail() {
        return "Grade"+ grade;
    }
}
