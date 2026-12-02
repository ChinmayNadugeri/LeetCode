class Solution {
    public long sumAndMultiply(int n) {
        int original=n;
        int digit=0;
        int rev=0;
        long finalrev=0;
        long sum=0;
        while(original>0){
            digit=original%10;
            if(digit!=0){
                rev=rev*10+digit;
                sum+=digit;
                original/=10;
            }
            else{
                original/=10;
            }
        }
        
        while(rev>0){
            digit=rev%10;
            finalrev=finalrev*10+digit;
            rev/=10;
        }
        return (long)(sum*finalrev);
    }
}