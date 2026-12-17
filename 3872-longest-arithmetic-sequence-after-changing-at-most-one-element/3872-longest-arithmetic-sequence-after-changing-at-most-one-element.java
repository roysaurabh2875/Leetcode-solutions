class Solution {
    public int longestArithmetic(int[] nums){
        int ans = solve(nums);

        reverse(nums);

        return Math.max(ans, solve(nums));
    }

    private int solve(int[] nums){
        int n = nums.length;

        int max = 2;
        int diff = nums[1] - nums[0];
        int left = 0;

        for(int right = 2; right < n; right++){

            if(nums[right] - nums[right - 1] == diff){
                max = Math.max(max, right - left + 1);
                continue;
            }

            int temp = right;
            int val = nums[right - 1] + diff;

            while(temp + 1 < n && nums[temp + 1] - val == diff){
                val = nums[++temp];
            }

            max = Math.max(max, temp - left + 1);

            left = right - 1;
            diff = nums[right] - nums[right - 1];
        }

        return max;
    }

    private void reverse(int[] nums) {
        int i = 0;
        int j = nums.length - 1;

        while(i < j){
            int temp = nums[i];
            nums[i++] = nums[j];
            nums[j--] = temp;
        }
    }
}