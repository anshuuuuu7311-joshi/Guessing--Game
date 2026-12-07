public class CopyArray
{
    public static void main(String[] args)
    {
        int[] nums={12,13,14,15};
        int[] copyNums=nums;

        
        System.out.println(nums[0]);

         System.out.println(copyNums[0]);
         nums[0]=100;
//in java assignment operator "=" doesnot cpy array for onbjects..copies the reference 
//when we doo int[] copynums=nums ;it is not copying array it is creating another label pointing to the same data'
//

        System.out.println(nums[0]);
        System.out.println(copyNums[0]);

    }
}