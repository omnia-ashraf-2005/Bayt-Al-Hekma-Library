public class DVD extends libararyitem{
    private int durationMinutes;

    public DVD(int catalogueld, String title,  double dailyLateFee) {
        super(catalogueld, title, "DVD", 1.00);
        this.durationMinutes=durationMinutes;
    }

    @Override
    public String getExstraDetail() {
        return "Duration: "+durationMinutes;
    }
}
