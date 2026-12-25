class Solution {
    public boolean checkPerfectNumber(int num) {
        int n = num;
        if(n<=1){
           return false; 
        }
        int sum = 0;
        for(int i = 1; i<=n/2;i++){
            if(n%i==0){
                sum = sum + i;
            }
        }
        if(sum==num){
            return true;
        }
        return false;
    }
}