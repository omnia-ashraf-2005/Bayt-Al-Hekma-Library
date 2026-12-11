public abstract class libararyitem {
    private int catalogueld;
    private String title;
    private int borrowMemerId;
    private String typeName;
    private double dailyLateFee;

    public libararyitem(int catalogueld, String title, String typeName, double dailyLateFee) {
        this.catalogueld=catalogueld;
        this.title=title;
        this.typeName=typeName;
        this.dailyLateFee=dailyLateFee;
        this.borrowMemerId=0;
    }
    public abstract String getExstraDetail();
    public boolean isAvailable(){
        return borrowMemerId==0;
    }
    public boolean borrowby(int memberid){
        if(isAvailable()&& memberid>0){
            borrowMemerId=memberid;
            return true;
        }
        return false;
    }
    public boolean returnby(int borrowid){
        if(borrowMemerId==borrowid && borrowid>0){
            borrowMemerId=0;
            return true;
        }
        return false;
    }
    public double calculate(int daya){
        return dailyLateFee*daya;
    }
    public String getSummary(){
        String state;
        if(isAvailable())
            state="available";
        else
            state="not available";
        return typeName +"id: "+catalogueld +"title: "+title +getExstraDetail() +"state: "+ state;
    }

    public int getCatalogueld() {
        return catalogueld;
    }

    public String getTitle() {
        return title;
    }

    public int getBorrowMemerId() {
        return borrowMemerId;
    }

    public String getTypeName() {
        return typeName;
    }

    public double getDailyLateFee() {
        return dailyLateFee;
    }
}