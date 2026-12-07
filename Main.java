import java.util.Scanner;

public class Main
{
    public static void main(String[] args)
    {
   Scanner scan=new Scanner(System.in);
   System.out.println("enter yoyur name");
   String name= scan.nextLine();
   
   
   System.out.println("enter your age");
   int age= scan.nextInt();
  scan.nextLine();

   System.out.println("enter your email");
   String email= scan.nextLine();
   System.out.println("your name is "+ name);
   System.out.println("your age is "+age);
   System.out.println("your email is "+email);
   
   scan.close();

    }
}