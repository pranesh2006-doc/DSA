class Solution {
    public int firstMatchingIndex(String s) {
        int n=s.length();
        if(n==1){
            return 0;
        }
        int r=n-1;
        int l=0;
        while(l<=r){
            if(s.charAt(l)==s.charAt(r)){
                return l;
            }else{
                l++;
                r=n-l-1;
            }
        }
        return -1;
    }
}