import java.util.Scanner;


public class Marks
{
public static void main(String[] args)
{
    System.out.println("enter your marks");
    Scanner scan=new Scanner(System.in);
    int marks=scan.nextInt();

    if(marks>=0 && marks<40)
    {
        System.out.println("D");
    }
   else if(marks>=40 && marks<60)
    {
        System.out.println("C");
    }
     else if(marks>=60 && marks<80)
    {
        System.out.println("B");
    }
    else if(marks>=80 && marks<=100)
    {
        System.out.println("A");
    }
}

}