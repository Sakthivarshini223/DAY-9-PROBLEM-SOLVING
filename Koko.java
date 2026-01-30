public class Koko{
    static int minEatingSpeed(int[] piles, int h) {
       int low=1;
       int high=0;
       for(int i:piles){
        high=Math.max(high,i);
       }
       int ans=0;
       while(low<=high){
        int mid=low+(high-low)/2;
        long hr=0;
        
        for(int i:piles){
            hr+=(i+mid-1)/mid;
        }
        if(hr<=h){
            ans=mid;
            high=mid-1;
        }
        else{
            low=mid+1;
        }
       }
       return ans;
        
    }

    public static void main(String args[]){
        int[] n={3,6,7,11};
        int h=8;
        System.out.print(minEatingSpeed(n,h));
    }
}