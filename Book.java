public class Book extends libararyitem {
    private  String author;
    public Book(int catalogueld, String title, String author){
        super(catalogueld,title,"Book",0.50);
        this.author=author;
    }

    @Override
    public String getExstraDetail() {
        return "Author: "+ author;
    }


}
