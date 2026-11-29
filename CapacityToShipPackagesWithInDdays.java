class Solution {
    public int shipWithinDays(int[] weights, int days) {
        int low=0,high=0;
        for(int i =0;i<weights.length;i++){
            low=Math.max(low,weights[i]);
            high+=weights[i];
        }
        while(low<=high){
            int mid= low+(high-low)/2;
            int requiredDays=findDays(weights,mid);
            if(requiredDays<=days){
                high=mid-1;
            }
            else{
                low=mid+1;
            }
        }
        return low;
        }
        public int findDays(int[] weights,int capacity){
            int day=1;
            int load=0;
            for(int i =0;i<weights.length;i++){
                if(load+weights[i]>capacity){
                    day++;
                    load=weights[i];
                }
                else{
                    load+=weights[i];
                }
                }
                return day;
                }
            }
        
