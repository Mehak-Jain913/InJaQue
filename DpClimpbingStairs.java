public class DpClimpbingStairs{
    public static int totalWays(int n,int[] dp){
        if(n<=2){
            return n;
        }
        if(dp[n]!=0){
            return dp[n];
        }
       dp[n]=totalWays(n-2, dp)+totalWays(n-1, dp);
       return dp[n];
    }
    public static void main(String[] args) {
        int n=5;
        int[] dp=new int[n+1];
        System.out.println(totalWays(n,dp));;
    }
}