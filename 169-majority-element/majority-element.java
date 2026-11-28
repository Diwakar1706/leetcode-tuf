class Solution {
    public int majorityElement(int[] nums) {
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int x:nums){
            if(map.containsKey(x)){
                int freq=map.get(x);
                map.put(x,freq+1);
            }else{
                map.put(x,1);
            }
        }
        int req=nums.length/2;
        for(int key:map.keySet()){
            if(map.get(key)>req){
                return key;
            }
        }
        return -1;

        
    }
}