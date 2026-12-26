class FloorAnum{
    public static void main(String args[]){
         int[] nums = {2, 4, 6, 8, 10, 12};
         int target = 7;
         int ans = flooranum(nums, target);
         System.out.println(ans);
    }

    static int flooranum(int[] nums, int target){
        int s = 0; 
        int e = nums.length - 1;
        while(s<=e){
            int mid = s + (e-s)/2;
            if(target > nums[mid])
                s = mid +1;
            else if(target <nums[mid])
                e = mid - 1;
            else if(target == nums[mid])
                return mid;
            else
                return e;
        }
        return e;

    }
}