class Solution {
    public int distinctIntegers(int n) {
        int x=1;
        int count=0;
        for(int i=1;i<=n;i++){
            if(x%i==1){
                count++;
            }
        }
        return count;
    }
}