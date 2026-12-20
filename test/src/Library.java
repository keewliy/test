package library;

public class Library{
    private String name;
    private int totalBooks;
    private boolean open;

    public Library(){
        this("Unknown Library",0,false);
    }
    public Library(String name,int totalBooks,boolean open){
        setName(name);
        setTotalBooks(totalBooks);
        setOpen(open);
    }

    public String getName(){
        return name;
    }
    public int getTotalBooks(){
        return totalBooks;
    }

    public boolean getOpen(){
        return open;
    }
    public void setName(String name){
        if (name!= null&&!name.trim().isEmpty()){
            this.name=name;
        }
    }

    public void setTotalBooks(int totalBooks){
        if (totalBooks>= 0){
            this.totalBooks=totalBooks;
        }
    }

    public void setOpen(boolean open){
        this.open = open;
    }

    public boolean hasBooks(){
        return totalBooks>0;
    }

    public void addBook(){
        totalBooks++;
        System.out.println("A book was added to the library.");
    }
    public void showInfo(){
        System.out.println("Library: "+name);
        System.out.println("Total books: "+ totalBooks);
        System.out.println("Open: "+ open);
    }
}