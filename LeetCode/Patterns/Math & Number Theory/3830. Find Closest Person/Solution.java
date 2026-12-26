class Solution {
    public int findClosest(int x, int y, int z) {
        int first=Math.abs(z-x);
        int second=Math.abs(z-y);
        if(first<second){
            return 1;
        }
        else if(second<first){
            return 2;
        }
        else{
            return 0;
        }
    }
}