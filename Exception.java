

class lessmarks extends Exception
{
    public lessmarks(String message)
    {
       super(message);
    }
}

import java.util.Scanner;

public class Exception
{
    public static void main(String[] args)
     {
    Scanner sc=new Scanner(System.in);
    System.out.println("Please enter marks in java:");
    double marks;
    {
        if(marks<35)
        System.out.println("You failed\n");
   

    else
    System.out.println("You scored:"+marks);
    }

try{
    marks=sc.nextDouble();
}
catch(lessmarks e) 
{
    
}

}
}