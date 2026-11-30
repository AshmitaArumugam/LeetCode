class Solution {
    public int[] shuffle(int[] nums, int n) {
        int y=n;
        int x=0;
        int[] arr=new int[nums.length];
        for(int i=0;i<nums.length;i+=2)
        {
            arr[i]=nums[x];
            arr[i+1]=nums[y];
            x++;
            y++;
        }
        return arr;
    }
}