public class Book {
    private String title;
    private String genre;
    private int noOfPages;
    private double price;

    public Book(){

    }
    public Book(String title, String genre, int noOfPages, double price){
        this.title = title;
        this.genre = genre;
        this.noOfPages = noOfPages;
        this.price = price;

    }

    public String getTitle() {
        return title;
    }

    public String getGenre() {
        return genre;
    }

    public int getNoOfPages() {
        return noOfPages;
    }

    public double getPrice() {
        return price;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public void setNoOfPages(int noOfPages) {
        this.noOfPages = noOfPages;
    }

    public void setPrice(double price) {
        this.price = price;
    }



    public String toString(){
        return "title" + getTitle()+
                "\ngenre of the book: " + getGenre() +
                "\nnumber of pages: " + getNoOfPages() +
                "\nprice of the book: " + getPrice();
    }
}
