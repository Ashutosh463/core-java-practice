class CeilingAnum{
    public static void main(String args[]){
        int[] arr = {2, 4, 6, 8, 10, 12, 14};
        int target = 5;
        int ans = Ceilingnum(arr, target);
        System.out.println(ans);
    }

    static int Ceilingnum(int[] arr, int target){
            int s = 0;
            int e = arr.length - 1;
            while(s<=e){
                int mid = s + (e-s)/2;
                if(target>arr[mid]){
                    s = mid + 1;
                }
                else if(target < arr[mid]){
                    e = mid - 1;
                }
                else if (target == arr[mid]){
                    return mid;
                }
                else{
                    return s;
                }
            }
            if(target > arr[arr.length-1]){
                return -1;
            }
    return s;
}
}
