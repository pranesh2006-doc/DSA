class Solution {
    public boolean isSameAfterReversals(int num) {
        int m=num;
        int sum=0;
        int cum=0;
        while(num!=0){
            int h=num%10;
            sum=(sum*10)+h;
            num=num/10;
        }
          while(sum!=0){
            int h=sum%10;
            cum=(cum*10)+h;
           sum=sum/10;
        }

        if(cum==m){
             return true;
        }else{
            return false;
        }
    }
}