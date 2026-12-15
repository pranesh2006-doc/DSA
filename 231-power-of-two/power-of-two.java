class Solution {
    public boolean isPowerOfTwo(int n) {
       int i=0;
        double result=0;
        while(result<n){
         result = Math.pow(2, i);
        if(result==n){
            return true;
        }
        i++;
                }
                return false;
            }
}