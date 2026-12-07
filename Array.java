import java.util.Arrays;
public class Array
{
    public static void main(String[] args)
    {
        int []scores={11,22,35,70};
        for(int i=0;i<=3;i++)
        {
            System.out.println("Array is "+ Arrays.toString(scores));

        }
        System.out.println("length "+scores.length);
         System.out.println("frst element "+scores[0]);
         System.out.println("last element "+scores[scores.length-1]);

    }
}