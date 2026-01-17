 import java.util.Scanner;
 class Book 
{
  String title;
  double price;
  String author;
  double percent;
  double discount;
  
  public Book(String title,double price,String author,double discount){         //Parameterized constructor
    this.title=title;
    this.price=price;
    this.author=author;
    this.discount=discount;
  }
   public Book()
  {                                      //Default constructor
     this.title=" " ;
     this.price=0.0;
     this.author=" ";
  }
  Scanner sc=new Scanner(System.in);
  void acceptdetails()
  {
     System.out.println(" Enter the tile of the book:");
     title=sc.nextLine();
     System.out.println("Enter the author name of the respective book:");
     author=sc.nextLine();
     System.out.println("Enter the price for the book:");
     price=sc.nextDouble();
     System.out.println("Enter percent of discount:");
     discount=sc.nextDouble();
  }
  void discount()
  {
    System.out.println("Discount applied is(in percentage):"+discount);
   
  }
  void sell()
  {
     double priceafterdis= price-(price*discount/100);
     System.out.println(priceafterdis);
  }
  void display()
  {
    System.out.println("The book is:"+title);
    System.out.println("The author name is:"+author);
    System.out.println("The price of the book is:"+price);
  }
}

    class Bookdemo
{
    public static void main(String[] args) {
        Book b1=new Book();
        Book b2=new Book("Chemistry guide",1000,"RD Sharma",30);
        System.out.println("The details of the book");
        b1.acceptdetails();
        b1.discount();
        b1.display();
        System.out.println("After discount the price is:");
        b1.sell();
        System.out.println("Details of parameterized constructor:");
        b2.display();
        b2.discount();
        System.out.println("After discount for parameterized constructor:");
        b2.sell();
        
    }
}

