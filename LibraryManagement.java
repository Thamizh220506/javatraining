class Book
{
    private String title;

    Book(String title)
    {
        this.title = title;
    }

    public String getTitle()
    {
        return title;
    }

    void borrowRule()
    {
        System.out.println("General Borrow Rule");
    }
}

class PrintedBook extends Book
{
    PrintedBook(String title)
    {
        super(title);
    }

    void borrowRule()
    {
        System.out.println("Printed Book: Borrow for 7 days");
    }
}

class EBook extends Book
{
    EBook(String title)
    {
        super(title);
    }

    void borrowRule()
    {
        System.out.println("EBook: Borrow for 14 days");
    }
}

public class LibraryManagement
{
    public static void main(String args[])
    {
        Book b;

        b = new PrintedBook("Java");
        b.borrowRule();

        b = new EBook("Python");
        b.borrowRule();
    }
}