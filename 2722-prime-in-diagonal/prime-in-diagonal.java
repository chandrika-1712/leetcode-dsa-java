class Solution {
    public int diagonalPrime(int[][] nums) {
        int n=nums.length;
        int m=nums[0].length;
        int large=0;
        for(int i=0;i<n;i++){
            int a=nums[i][i];
            int b=nums[i][n-i-1];
            if(isPrime(a)){
                large=Math.max(a,large);
            }
            if(isPrime(b)){
                large=Math.max(b,large);
            }
        }
        return large;
    }
    boolean isPrime(int a){
        if(a<=1){
            return false;
        }
        if(a==2||a==3){
            return true;
        }
        if(a%2==0||a%3==0){
            return false;
        }
        for(int i=5;i*i<=a;i+=6){
            if(a%i==0||a%(i+2)==0){
                return false;
            }
        }
        return true;
    }
}