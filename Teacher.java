public class Teacher extends Member{
    private String department;

    public Teacher(int membershipid, String name, String department ){
        super(membershipid, name, "Teacher", 5);
        if(department.equals(null) ||department.trim().isEmpty()){
            throw new
                    IllegalArgumentException("department cannot be empty");
        }
        this.department=department;
    }

    @Override
    public String getExstraDetail() {
        return "Debartment"+ department;
    }
}
