public class Book {
    private String title;
    private double price;

    public Book(String title, double price) {
        this.title = title;
        this.price = price;
    }

    public void setPrice(double price) {
        if (price < 0.0) {
            this.price = 0.0;
        } else {
            this.price = price;
        }
    }

    public void printBookDetails() {
        System.out.println("-- Information's of " + this.title + " --");
        System.out.println("Title: " + title);
        System.out.println("Price: " + price + " TL.\n");
    }

    public double getPrice() {
        return this.price;
    }

    public String getTitle() {
        return this.title;
    }

}
