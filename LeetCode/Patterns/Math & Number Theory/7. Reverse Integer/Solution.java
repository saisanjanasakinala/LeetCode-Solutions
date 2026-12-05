class Solution {
    public int reverse(int x) {
        int rev=0;
        while(x!=0){
            int digit=x%10;
            rev=rev*10L+digit;
            x=x/10;
        }
        if(rev>2147483647L || rev< -2147483647L){
            return 0;
        }
        return (int)rev;
    }
}