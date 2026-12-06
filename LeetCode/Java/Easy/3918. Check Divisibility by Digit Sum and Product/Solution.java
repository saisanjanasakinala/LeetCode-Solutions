class Solution {
    public boolean checkDivisibility(int n) {
        int temp=n;
        int digitSum=0;
        int product=1;
        while(temp>0){
            int digit=temp%10;
             digitSum+=digit;
             product*=digit;
             temp=temp/10;

        }
        int sum=digitSum+product;
        if(n%sum==0){
            return true;
        }
        else{
            return false;
        }

    }
}