class Solution {
    public int rob(int[] nums) {

        if(nums.length ==1){
          return nums[0];
        }

        int withFirst = houseRobber(nums,false);
        int withOutFirst = houseRobber(nums,true);

        return Math.max(withFirst,withOutFirst);
        
    }

    public int houseRobber(int[] nums,boolean skipFirst){

        int prev1=0;
        int prev2=0;
        int start;
        int last;

        if(skipFirst){
          start = 1;
          last = nums.length-1;
        }
        else{
            start=0;
            last = nums.length-2;
        }

        for(int i=start; i<=last ;i++){
          int max = Math.max(prev1 ,prev2 + nums[i]);
          prev2 =prev1;
          prev1 =max;
        }

        return prev1;


    }
}
