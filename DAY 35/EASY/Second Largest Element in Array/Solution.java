public class Solution {
    public static void main(String[] args) {
        int[] arr = {-5,Integer.MIN_VALUE};
        Solution s = new Solution();
        System.out.println(s.secondLargest(arr));
    }
    public int secondLargest(int[] arr){
        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;
        for(int i = 0; i < arr.length ; i++){
            if(arr[i]>largest){
                secondLargest = largest;
                largest = arr[i];
            } else if (arr[i] < largest && arr[i] > secondLargest){
                secondLargest = arr[i];
            } else continue;
        }

        return secondLargest ==  Integer.MIN_VALUE? -1 : secondLargest;
    }
}
