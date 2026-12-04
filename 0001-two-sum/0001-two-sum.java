class Solution {
    public int[] twoSum(int[] nums, int target) {

        int n = nums.length;
        ArrayList<Integer> array = new ArrayList<>();

        for(int i = 0 ; i < n -1; i++){
            for(int j = i+1 ; j < n ; j++){
                if(nums[i]+nums[j]==target){
                    array.add(i);
                    array.add(j);
                    
                    break;
                }
            }
        }
        int[] arr = new int[array.size()];
        for (int i = 0; i < array.size(); i++) arr[i] = array.get(i);
        return arr;
        
    }
}