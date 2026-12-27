public class BruteForceApproach {
    public static void main(String[] args) {
        BruteForceApproach s = new BruteForceApproach();
        System.out.println(s.GCD(18, 48));
    }
    public int GCD(int n1, int n2) {
        // int minNo = Math.min(n1,n2);
        // int gcd = 1;
        // for(int i = 1; i <= minNo; i++){
        //     if(n1%i==0 && n2%i==0) gcd = i;
        // }
        // return gcd;
        
        int[] nums = {1,2,3,4};
        
//   int[] prefixArr = {1,3,6,10};
// intp[] Product    = {1,1,2,6}
    int[] prefixArr = new int[nums.length];
    int[] prefixProduct = new int[nums.length];
    prefixArr[0] = nums[0];
    for(int i = 1; i<prefixArr.length;i++){
        prefixArr[i] = nums[i] + prefixArr[i-1];
    }
    prefixProduct[0] = nums[0];
    for(int i = 1; i< nums.length; i++){
        prefixProduct[i] = nums[i-1] * prefixProduct[i-1];
    }
    for(int num : prefixProduct){
        System.out.println(num);
    }
    return 0;
    }
}
