class Solution {
    public int countDigits(int n) {
        // Code here
        if (n == 0) return 1;
                n = Math.abs(n);
        int res=0;
        while(n>0){
            n=n/10;
            res++;
        }
        return res;
    }
}