class Solution {
    public long maxProduct(int[] nums) {
        int n = nums.length;
        
        long max1 = Long.MIN_VALUE, max2 = Long.MIN_VALUE, max3 = Long.MIN_VALUE;
        long min1 = Long.MAX_VALUE, min2 = Long.MAX_VALUE;
        
        for (int num : nums) {
            long val = num;
            if (val >= max1) {
                max3 = max2;
                max2 = max1;
                max1 = val;
            } else if (val >= max2) {
                max3 = max2;
                max2 = val;
            } else if (val > max3) {
                max3 = val;
            }
            
            if (val <= min1) {
                min2 = min1;
                min1 = val;
            } else if (val < min2) {
                min2 = val;
            }
        }
        
        // Option 1: Take three elements directly without using the replacement to boost a pair
        long noBoost = Math.max(max1 * max2 * max3, max1 * min1 * min2);
        
        // Option 2: Pick two distinct elements and replace a third element with ±100,000
        long maxPairAbs = 0;
        long[] candidates = {
            Math.abs(max1 * max2),
            Math.abs(min1 * min2),
            Math.abs(max1 * min1),
            Math.abs(max1 * min2),
            Math.abs(max2 * min1)
        };
        if (n > 3) {
            // Also consider max3 paired with extremes
            candidates = new long[]{
                Math.abs(max1 * max2),
                Math.abs(min1 * min2),
                Math.abs(max1 * min1),
                Math.abs(max1 * min2),
                Math.abs(max2 * min1),
                Math.abs(max3 * min1),
                Math.abs(max3 * max1)
            };
        }
        for (long c : candidates) {
            if (c > maxPairAbs) {
                maxPairAbs = c;
            }
        }
        
        long withReplacement = 100_000L * maxPairAbs;
        
        return Math.max(noBoost, withReplacement);
    }
}