public class Magazine extends libararyitem{
    private int issueNumber;

    public Magazine(int catalogueld, String title, int issueNumber) {
        super(catalogueld, title, "Magazine", 0.25);
        this.issueNumber=issueNumber;
    }

    @Override
    public String getExstraDetail() {
        return "issue number: "+ issueNumber;
    }
}
