class Solution {
    public int majorityElement(int[] nums) {
        Map<Integer,Integer> a=new HashMap<>();
        int majority= nums.length/2;
        for(Integer k:nums){
            if(a.containsKey(k)){
                a.put(k,a.get(k)+1);
            }else{
                a.put(k,1);
            }
            if(a.get(k)>majority){
                return k;
            }
        }
        return -1;
                
                    }
                   
        
    }
