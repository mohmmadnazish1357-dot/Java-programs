import java.util.Scanner;
public class Stack
{
    private static final int MAX_SIZE=5;
    private int[] stackArray;
    private int top;
    public Stack()
    {
        stackArray=new int[MAX_SIZE];
        top = -1;

    }
    public void push(int value)
    { 
        if(top<MAX_SIZE-1)
        {
            stackArray[++top]=value;
            System.out.println("Pushed"+value);

        }
        else{
            System.out.println("Stack overflow,Cannot push"+value);

        }
    }
    public int pop()
    {
        if (top>=0)
        {
            int poppedvalue=stackArray[top--];
            System.err.println("Popped:"+poppedvalue);
            return poppedvalue;
        }
        else 
        {
            System.err.println("Stack underflow cannot pop from an empty stack");
            return -1;

        }
    }
    public int peek()
    {
        if(top>=0)
        {
            System.err.println("Peeked:"+stackArray[top]);
            return stackArray[top];

        }

        else
        {
            System.err.println("Stack is empty.Cannot peek");
            return -1;
        }
    }    
        public void display()
        {
            if (top>=0)
            {
                System.err.println("Stack Contents:");
                for (int i=0;i<=top;i++)
                {
                    System.err.print(stackArray[i]+" ");

                }
                System.err.println();
                
            }
            else
            {
                System.err.println("Stack is empty");
            }
        }
        public static void main(String[] args)
        {
            Stack stack=new Stack();
            Scanner sc=new Scanner(System.in);
            int choice;
            do
            {
             System.err.println("\nStack menu:");
             System.err.println("1.Push");
             System.err.println("2.pop");
             System.err.println("3.Peek");
             System.err.println("4.Display stack contents:");
             System.err.println("0.Exit");

             System.err.println("Enter your choice:");
             choice=sc.nextInt();

             switch(choice)
             {
                case 1:
                System.out.println("Enter the value to push:");
                int valueToPush=sc.nextInt();
                stack.push(valueToPush);
                break;

                case 2:
                stack.pop();
                break;
                
                case 3:
                stack.peek();
                break;
                
                case 4:
                stack.display();
                break;

                case 0:
                System.err.println("Exiting the program");
                break;

                default:
                    System.err.println("Invlaid chioce. Please try again");
             }
            }
            while(choice!=0);
            sc.close();
        
        }
    
}
