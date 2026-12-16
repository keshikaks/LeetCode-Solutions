class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        if (n <= 2) {
            return n;
        }

        int ans = 1;
        int noReplace = 1;      // Length ending at i with 0 replacements
        int prevNoReplace = 0;  // Length ending at i - 1 with 0 replacements
        int oneReplace = 1;     // Max length ending at i using 1 replacement
        int replacedTail = nums[0]; // Tail value when extending a 1-replacement run

        for (int i = 1; i < n; i++) {
            int nextNoReplace = (nums[i] >= nums[i - 1]) ? noReplace + 1 : 1;

            int nextOneReplace = 1;
            int nextReplacedTail = nums[i];

            // Option 1: Extend an existing 1-replacement subarray if nums[i] fits its tail
            if (nums[i] >= replacedTail) {
                nextOneReplace = Math.max(nextOneReplace, oneReplace + 1);
                nextReplacedTail = nums[i];
            }

            // Option 2: Replace nums[i] itself to continue the 0-replacement subarray ending at i - 1
            // Setting nums[i] = nums[i - 1] keeps the run valid with tail nums[i - 1]
            if (noReplace + 1 >= nextOneReplace) {
                nextOneReplace = noReplace + 1;
                nextReplacedTail = nums[i - 1];
            }

            // Option 3: Replace nums[i - 1] to bridge the 0-replacement run ending at i - 2 with nums[i]
            if (i >= 2 && nums[i] >= nums[i - 2]) {
                int bridgedLen = prevNoReplace + 2;
                if (bridgedLen >= nextOneReplace) {
                    nextOneReplace = bridgedLen;
                    nextReplacedTail = nums[i];
                }
            }

            // Option 4: Replace the element right before the current no-replacement run (index i - nextNoReplace)
            int beforeIdx = i - nextNoReplace;
            if (beforeIdx >= 0) {
                int prependLen = nextNoReplace + 1;
                if (prependLen > nextOneReplace) {
                    nextOneReplace = prependLen;
                    nextReplacedTail = nums[i];
                }
            }

            prevNoReplace = noReplace;
            noReplace = nextNoReplace;
            oneReplace = nextOneReplace;
            replacedTail = nextReplacedTail;

            ans = Math.max(ans, Math.max(noReplace, oneReplace));
        }

        return ans;
    }
}