class Solution {
    public int climbStairs(int n) {
        if(n<=2){
            return n;
        }

        Map<Integer , Integer> dp = new HashMap<>();

        dp.put(n,1);
        dp.put(n-1,1);

        for(int i=n-2 ; i>=0 ; i--){
            dp.put(i , dp.get(i+1)+dp.get(i+2));
        }

        return dp.get(0);
    }
}