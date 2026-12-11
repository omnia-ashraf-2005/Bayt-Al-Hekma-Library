public abstract class Member {
    private int membershipid;
    private String name;
    private String typename;
    private int borrowinglimt;
    private int borrowedcount;
    public Member(int membershipid,String name,String typename,int borrowinglimt){
        this.membershipid=membershipid;
        this.name=name;
        this.typename=typename;
        this.borrowinglimt=borrowinglimt;
        this.borrowedcount=0;
    }
    public abstract String getExstraDetail();
    public boolean canborrow(){
        return borrowedcount<borrowinglimt;
    }
    public void addBorrow(){
        borrowedcount++;
    }
    public void removeBorrow(){
        if(borrowedcount>0)
            borrowedcount--;
    }
    public String getSummery(){
        return typename +"id: "+membershipid +"name: "+name +"Borrowed: "+ borrowedcount+"/"+ borrowinglimt
                +getExstraDetail();
    }

    public int getMembershipid() {
        return membershipid;
    }

    public String getTypename() {
        return typename;
    }

    public String getName() {
        return name;
    }

    public int getBorrowinglimt() {
        return borrowinglimt;
    }

    public int getBorrowedcount() {
        return borrowedcount;
    }
}
