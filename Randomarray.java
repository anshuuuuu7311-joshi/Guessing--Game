import java.util.Scanner;
import java.util.Random;
import java.util.Arrays;

public class Randomarray
{
    public static void main(String[] args)
    {
        System.out.println("enter array size ");
        Scanner scan=new Scanner(System.in);
        int size=scan.nextInt();
         
        int[] arr=new int[size];
        Random random=new Random();
        for(int i=0;i<size;i++)
        {
            arr[i]=random.nextInt(100);
          
        }
        System.out.println("Array is "+ Arrays.toString(arr));

    }
}