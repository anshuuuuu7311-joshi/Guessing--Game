//Read 2 numbers read two operators add, sub, multi, divide, using switch operator
import java.util.Scanner;
public class Hw1
{
    public static void main(String[] args)
    {
        System.out.println("enter 2 numbers");
        Scanner scan=new Scanner(System.in);
        int a=scan.nextInt();
        int b=scan.nextInt();
        scan.nextLine();
        System.out.println("enter operation name");
        String operation=scan.nextLine();
         switch(operation)
         {
            case "add":
             
                int add=a+b;
                System.out.println("sum is "+add);
                 break;
            case "subtract":
               
                int subtract=a-b;
                System.out.println("difference is "+subtract);
                break;
            case "multiply":
              
                int multiply=a*b;
                System.out.println("product is "+multiply);
                break;
            case "divide":
               
                int divide=a/b;
                System.out.println("quotient is "+divide);
                break;
            default: 
            {
                 System.out.println("error ");
            }
         }

           }
}