class Solution {
    public int singleNumber(int[] nums) {
        HashMap<Integer,Integer> hash = new HashMap<>();
        int freq=0;
        for(int i=0;i<nums.length;i++)
        {
            hash.put(nums[i],hash.getOrDefault(nums[i],0)+1);
        }
            for (Map.Entry<Integer, Integer> entry : hash.entrySet()) {
            if (entry.getValue() == 1) {
                return entry.getKey();
            }
        }
        
        return -1;
    }
}