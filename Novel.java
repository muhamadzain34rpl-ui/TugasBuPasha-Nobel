public class Novel {
    //property/atribut/variable
    private int ISBN;
    private String title;
    private String author;
    private double price;
    //Default constructor
    public Novel() {
        ISBN =0;
        title = "Pembasmi Setan";
        author = "habib";
        price = 0.0;
    }
    //Constructor parameter 
    public Novel(int i, String t, String a, double p) {
        ISBN = i;
        title = t;
        author = a;
        price = p;
    }   
    //Getter
    public int getISBN() {
        return ISBN;
    }
    public String getTitle() {
        return title;
    }
    public String getAuthor() {
        return author;
    } 
    public double getPrice() {
        return price;
    }
    //Setter
    public void setISBN(int i) {
        ISBN = i;
    }
    public void setTitle(String t) {
        title = t;
    }
    public void setAuthor(String a) {
        author = a;
    }
    public void setPrice(double p) {
        price = p;
    }

    public void display() {
        System.out.println("ISBN: " + ISBN);
        System.out.println("Title: " + title);  
        System.out.println("Author: " + author);
        System.out.println("Price: " + price);
    }
}
