class book
{
    String title;
    String author;
    book(String title,String author)
    {
        this.title=title;
        this.author=author;
    }

    void display()
    {
        System.out.println(title+":"+author);
    }
}
class Main{
    public static void main(String[]args)
    {
        book b1=new book("will","radan");
        book b2=new book("shpere","arjun");
        b1.display();
        b2.display();
    }
}