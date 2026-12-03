class Solution {
    public int longestConsecutive(int[] nums) {
        int res =0;
        HashSet<Integer> set = new HashSet<>();
        for(int i=0;i<nums.length;i++){
            set.add(nums[i]);
        }
        for(int i=0;i<nums.length;i++){
            if(!set.contains(nums[i]-1)){
            int streak=0,curr=nums[i];
            while(set.contains(curr)){
                streak++;
                curr++;
            }
         res=Math.max(res,streak);
            }
        }
    return res;
    }
}
