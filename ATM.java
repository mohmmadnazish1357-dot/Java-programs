import java.util.Scanner;
class Bank
{
 Scanner sc=new Scanner(System.in);
 static double accoountno= 101010;
static double pin= 0000;
 static double balance=0;
 public boolean login()
 {
    System.out.println("Welcome to our ATM Machne");
    System.out.println("Enter account number:");
   int account=sc.nextInt();
    if(account!=accoountno)
    {
        return false;
    }
   
    System.out.println("Enter password:");
   int password=sc.nextInt();

    if(password==pin)
    {
    System.out.println("Login successfull");
        return true;
         }
    else
    {
    System.out.println("Invalid account details");
    return false;
    }
 }
 public void banking()
 {
   System.out.println("-----Banking Menu-----");
   System.out.println("1.Deposit");
   System.out.println("2.Withdraw");
   System.out.println("Please enter you choice:");
   int choice=sc.nextInt();
   switch(choice)
   {
    case 1:
        deposit();
        break;
    case 2:
        Withdraw();
        break;
    default:
        System.out.println("Invalid choice please try again");        
   }
 }
 void deposit()
 {
    System.out.println("Enter the amount you want to deposit:");
    double amount=sc.nextDouble();
   if(amount>0)
   {
    balance+=amount;
    System.out.println("Deposit Successfull");   
   }
   else
   System.out.println("Invalid amount");
 }
 void Withdraw()
 {
    System.out.println("Enter the amount to withdraw:");
    double amount=sc.nextDouble();
    if(amount>0 && amount<balance)
    {
    balance-=amount;
    System.out.println("Withdraw successfull");
    }
    else
    System.out.println("Insufficient balance in accout");
 }
 public void checkbalance()
 {
    System.out.println("Balance:$"+balance);

 }
}
 class ATM
 {
    public static void main(String[] args) {
        Scanner sc=new Scanner (System.in);
        Bank b = new Bank();
        if(!b.login())
        {
            System.out.println("Invalid account details");
            return;
        }
        while(true)
        {
        int ch;
        System.out.println("\n----WELCOME TO ATM----\n");
        System.out.println("1.Banking");
        System.out.println("2.Balance");
        System.out.println("3.Exit");
        System.out.println("Enter your choice:");
        ch=sc.nextInt();
        
        switch (ch)
         {
            case 1:
                b.banking();
                break;
            case 2:
                b.checkbalance();
                break;
            case 3:
                System.out.println("Thank you for using ATM");
               System.exit(0);
                break;
            default:
                System.out.println("Invalid option");

               
        }

    }
 }
 }