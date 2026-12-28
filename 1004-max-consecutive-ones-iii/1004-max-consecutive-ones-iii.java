class Solution {
    public int longestOnes(int[] nums, int k) {
        int l = 0;
        int zCnt = 0;
        int mxLen = 0;
        for (int r = 0; r < nums.length; r++) {
            if (nums[r] == 0)
                zCnt++;
            while (zCnt > k) {
                if (nums[l] == 0) {
                    zCnt--;
                }
                l++;
            }
            mxLen = Math.max(mxLen, (r - l + 1));
        }
        return mxLen;
    }
}