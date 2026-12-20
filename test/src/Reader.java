package library;

public class Reader  {
    private String name;
    private int age;
    private int borrowedBooks;

    public Reader(){
        this("Unknown",18,0);
    }

    public Reader(String name,int age,int borrowedBooks){
        setName(name);
        setAge(age);
        setBorrowedBooks(borrowedBooks);
    }

    public String getName(){
        return name;
    }

    public int getAge(){
        return age;
    }

    public int getBorrowedBooks(){
        return borrowedBooks;
    }

    public void setName(String name){
        if(name!=null && !name.trim().isEmpty()){
            this.name=name;
        }
    }

    public void setAge(int age){
        if(age>0&&age<=120){
            this.age=age;
        }
    }

    public void setBorrowedBooks(int borrowedBooks){
        if(borrowedBooks>=0){
            this.borrowedBooks=borrowedBooks;
        }
    }

    public boolean canBorrowMore(){
        return borrowedBooks<5;
    }

    public void borrowBook(){
        if(canBorrowMore()){
            borrowedBooks++;
            System.out.println(name+"borrowed a book.");
        }else {
            System.out.println("Borrowing limit reached.");
        }
    }

    public void showInfo(){
        System.out.println("Reader: "+name);
        System.out.println("Age: "+age);
        System.out.println("Borrowed books: "+ borrowedBooks);
    }
}