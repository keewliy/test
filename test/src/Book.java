package library;

public class Book {
    private String title;
    private int pages;
    private double price;
    private boolean available;

    private static int bookCount = 0;

    public Book() {
        this("Unknown", 1,0,true);
    }

    public Book(String title,int pages,double price,boolean available){
        setTitle(title);
        setPages(pages);
        setPrice(price);
        setAvailable(available);
        bookCount++;
    }

    public String getTitle(){
        return title;
    }

    public int getPages(){
        return pages;
    }

    public double getPrice(){
        return price;
    }

    public boolean getAvailable(){
        return available;
    }

    public void setTitle(String title){
        if (title != null &&!title.trim().isEmpty()){
            this.title = title;
        }
    }
    public void setPages(int pages){
        if(pages>0){
            this.pages=pages;
        }
    }

    public void setPrice(double price){
        if (price >= 0 && !Double.isNaN(price)
        && !Double.isInfinite(price)){
            this.price=price;
        }
    }
    public void setAvailable(boolean available){
        this.available=available;
    }

    public boolean isExpensive(){
        return price>5000;
    }

    public void applyDiscount(){
        price=price*0.9;
    }
    public static int getBookCount(){
        return bookCount;
    }

    public void showInfo(){
        System.out.println("Title: "+title);
        System.out.println("Pages: " + pages);
        System.out.println("Price: " + price);
        System.out.println("Available: "+ available);
    }
}