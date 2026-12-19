public class Solution {
    public static void main(String[] args) {
        Solution s = new Solution();
        int[] ratings = {1,2,87,87,87,2,1};
        System.out.println(s.candy(ratings));
    }
    public int candy(int[] ratings){
        int[] candyArray = new int[ratings.length];

        // initial condition of having atleast 1 candy
        for(int i = 0; i < candyArray.length; i++){
            candyArray[i] = 1;
        }

        // left to right traversal for right neighbour children  
        for( int i = 1 ; i < candyArray.length; i++){
            if(ratings[i] > ratings[i-1]) candyArray[i]=candyArray[i-1]+1;
        }

        // right to left traversal for left neighbour children
        for ( int i = candyArray.length-2; i>-1 ; i --){
            if(ratings[i] > ratings[i+1]) candyArray[i] = Math.max(candyArray[i], candyArray[i+1]+1);
        }

        // calculate total candies
        int totalCandies = 0;
        for(int candyCount : candyArray){
            totalCandies+=candyCount;
        }
        return totalCandies;
    }
}
