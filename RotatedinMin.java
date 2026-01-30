public class RotatedinMin{
    static int findMin(int[] num){

        int low = 0, high = num.length - 1;

        while (low <= high) {
           
            if (num[low] <= num[high]) {
                return num[low];
            }

            int mid = low + (high - low) / 2;

            if (mid > 0 && num[mid] < num[mid - 1]) {
                return num[mid];
            }
            if (num[low] <= num[mid]) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return -1;
  
}

    public static void main(String args[]){
         int[] arr = {4, 5, 1, 2, 3};
        System.out.println(findMin(arr));
    }
}