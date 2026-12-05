class Solution {
    public int minEatingSpeed(int[] piles, int h) {

        int maxSpeed=0;
        int totalSpeed=Integer.MAX_VALUE;
        for(int i=0;i<piles.length;i++){
            if(piles[i]>maxSpeed) maxSpeed=piles[i];
        }
        int left=1;
        int right=maxSpeed;
        while(left <=right){
            int mid=(left+right)/2;
            int currentSpeed=0;
            for(int pile : piles ){
                 currentSpeed += (pile+mid-1)/mid; 
           }
           if(currentSpeed <= h){
                if(currentSpeed < totalSpeed) {
                    totalSpeed=currentSpeed;
                }
                right=mid-1;
           }
           else left=mid+1;
        }
        return left;
    }
}
