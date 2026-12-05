class Solution {
    public int countSuffix(int[] nums, int[] target) {
        int n = nums.length;
        int c = 0;
        HashMap<Integer,Integer> map1 = new HashMap<>();
        HashMap<Integer,Integer> map2 = new HashMap<>();
        for(int i = 0;i<n;i++){
            map1.put(nums[i],map1.getOrDefault(nums[i],0)+1);
            map2.put(target[i],map2.getOrDefault(target[i],0)+1);
        }
        if(!map1.equals(map2)) return 0;
        int r = n-1;
        for(int i = 0;i<n;i++){
            if(nums[i]!=target[i]){
                r = i;
                break;
            }
        }
        int l = 0;
        for(int i = n-1;i>0;i--){
            if(target[i]>target[i-1]){
                l = i;
                break;
            }
        }
        c = Math.max(0,r-l+1);
        return c;
    }
}