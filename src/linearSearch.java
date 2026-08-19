public class linearSearch {

    public static void main(String[] args) {
        int nums[] = { 5,7,9,11,13};
        int target = 11;
        /*int nums[] = new int[30];
        int target = 11;*/

        int result1 =  linearSearc(nums,target);
        int result2 =  binarySearc(nums,target, 0, nums.length-1);  //linearSearc(nums,target);
        System.out.println("Steps taken by Binary search :"+result2);
        if(result1!=-1)
        System.out.println("Element found at :"+result1);
        else
            System.out.println("Element not found");
    }

    public static int linearSearc(int[] nums, int target) {
    int steps = 0;
        for(int i=0; i<nums.length;i++) {
            steps++;
            if (nums[i] == target) {
                System.out.println("Steps by Linear search :" + steps);
            return i;
           }
        }
        return -1;
    }

    //binary search algowith Recursive call

    public static int binarySearc(int[] nums, int target, int left, int right) {

        int steps = 0;
        if(left <= right) {
            steps++;
            int mid = (left+right)/2;
            if(nums[mid] == target)
                 return mid;
            else if (nums[mid] < target)
               return binarySearc(nums,target,mid+1,right);
            else
                return binarySearc(nums,target,left,mid-1);
        }
        System.out.println("Steps taken by Binary search :"+steps);
        return -1;
    }
    /*public static int binarySearc(int[] nums, int target) {

        int left = 0;
        int right = nums.length-1;
        int steps = 0;
        while(left <= right) {
            steps++;
            int mid = (left+right)/2;

            if(nums[mid] == target) {
                System.out.println("Steps taken by Binary search :"+steps);
                return mid;
            }
            else if (nums[mid] < target) {
                left = mid+1;
            }
            else
                right = mid-1;

        }
        System.out.println("Steps taken by Binary search :"+steps);
        return -1;
    }*/
}
