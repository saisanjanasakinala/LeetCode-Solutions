class Solution {
    public int sumOfEncryptedInt(int[] nums) {
       int sum=0;
       for(int i=0;i<nums.length;i++){
        int count=0;
        int max=0;
        int n=nums[i];
        int temp=n;
        while(temp>0){
            int digit=temp%10;
            max=Math.max(max,digit);
            count++;
            temp=temp/10;
        }
        int encrypted=0;
        for(int j=0;j<count;j++){
            encrypted=encrypted*10+max;

        }
        sum+=encrypted;
       }
       return sum;
    }
}