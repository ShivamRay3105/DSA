class Solution {
    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(s.canMeasureWater(3, 5, 4));
    }
    public boolean canMeasureWater(int x, int y, int target) {
        if(x+y<target) return false;
        if(x+y==target) return true;

        int top1=0;
        int top2=0;

        while(true){
            
                if(top1 == 0){
                    while(top1<x){
                        top1++;
                    }
                }
                while(top2<y && top1>0){
                    top1--;
                    top2++;
                }
                if(top1 == target || top2 == target || top1+top2 == target) return true;
                if(top2 == y) top2=0;
                if(top1 == 0 && top2 ==0) return false;
        }
    }
}