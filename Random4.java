import java.util.Scanner;
import java.util.Random;
import java.util.Arrays;

public class Random4
{
    public static void main(String[] args)
    {
      int[][] arr={{1,2,3,4},{4,5,6,7},{7,8,9,10}};
        // Random random=new Random();
        // for(int i=0;i<arr.length;i++)
        //  {
        //     for(int j=0;j<arr[0].length;j++)
        //     {
        //         System.out.println("array is " +Arrays.toString(arr));
        //     }

        //   }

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