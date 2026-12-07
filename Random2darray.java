import java.util.Scanner;
import java.util.Random;
import java.util.Arrays;

public class Randomarray
{
    public static void main(String[] args)
    {
       // System.out.println("enter array size1 ");
       

        // Scanner scan=new Scanner(System.in);
        // int size1=scan.nextInt();


        // System.out.println("enter array size2");
        // int size2=scan.nextInt();
         
        // int[][]arr= new int[size1][size2];

         int[][]arr={{1,2,3},{4,5,6},{7,8,9}};


        Random random=new Random();
        for(int i=0,;i<size1,;i++)
         {
            for(int j=0;j<size2;j++)
            {
                System.out.println("array is " +Arrays.toString(arr));
            }

          }

//for each loop
for(int[] ar:arr)
{
    for(int a:ar)
    {
      System.out.print(a+"\t");
    }
    System.out.println();
}

        

    }
}