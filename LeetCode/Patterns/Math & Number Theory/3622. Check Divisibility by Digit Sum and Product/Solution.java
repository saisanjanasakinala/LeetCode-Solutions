class Solution {
    public boolean checkDivisibility(int n) {
        int digitSum=0;
        int product=0;
        int digit=n%10;
        digitSum+=digit;
        product*=digit;
        int sum=digitSum+product;
        if(n%sum==0){
            return true;
        }
        else{
            return false;
        }

    }
}