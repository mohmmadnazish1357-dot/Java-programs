
import java.util.Scanner; 
import java.util.jar.Attributes;
import javax.print.attribute.standard.MediaSize;
class Student
{
    String name;
    String USN;
    int s1;
    int s2;
    int s3;
    
    Student(){
    this.name=name;
    this.USN=USN;
    this.s1=s1;
    this.s2=s2;
    this.s3=s3;
    } 
    Scanner sc= new Scanner(System.in);
     void acceptdetails()
     {
        System.out.println("Please enter your name:");
        name=sc.nextLine();
        System.out.println("Enter your USN");
        USN=sc.nextLine();
        System.out.println("Please enter your marks in any three subjects");
        s1=sc.nextInt();
        s2=sc.nextInt();
        s3=sc.nextInt();


     }
     void displaydetails()
     {
        System.out.println("The given details are as follows:");
        System.out.println("Name:"+ name);
         System.out.println("USN:"+USN);
          System.out.println("Subject 1:"+ s1);
           System.out.println("Subject 2:"+ s2);
            System.out.println("Subject 3:"+ s3);
            double sum=s1+s2+s3;
            double total=75;
           double percentage = (sum/total)*100;

             System.out.println("Result:"+ percentage);

     }
    
     public static void main(String[] args) {
         
         Student student= new Student();
         student.acceptdetails();
           System.out.println(" ");
            student.displaydetails();

         
     }


}