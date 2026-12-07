import java.util.Scanner;
 
public class NameofDay
{
 public static void main(String[] args)
 {
    System.out.println("enter a number ");
    Scanner scan=new Scanner(System.in);
    int num= scan.nextInt();

    switch(num)
    {
        case 1:
            System.out.println("Sunday");
            break;
        case 2:
            System.out.println("MOnday");
            break;
        case 3:
            System.out.println("Tuesday");
            break;
        case 4:
            System.out.println("wednesday");
            break;
        default:
             System.out.println("invalid");
    }
 }
}