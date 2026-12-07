import java.util.Random;
import java.util.Scanner;
public class GuessingGame
{
public static void main(String[] args)
{
    int count=0;
    Random random=new Random();
    int target=random.nextInt(100);
    
    
    while(true){
       count++;

    System.out.println("---guess a number btwm 1-100---");
    Scanner scan =new Scanner(System.in);
    int num=scan.nextInt();
    
        if(num<target)
       {
          System.out.println("Too low--guess higher");

       }
       else if(num>target)
       {
          System.out.println("Too high--guess lower");

       }
    
       else if(num==target)
      {
        System.out.println("--Hurraayyy correct guess--");
        System.out.println("Attempt=" +count);
        break;
      }
      else
      {
       System.out.println("-invalid-"); 
      }
    }
    
}
}