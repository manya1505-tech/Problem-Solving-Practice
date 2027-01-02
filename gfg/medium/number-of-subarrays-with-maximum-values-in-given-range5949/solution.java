
class Solution {

    int count(int[] arr, int limit) {
        int count = 0;
        int ans = 0;

        for (int num : arr) {
            if (num <= limit) {
                count++;
            } else {
                count = 0;
            }

            ans += count;
        }

        return ans;
    }

    public int countSubarrays(int[] arr, int l, int r) {
        return count(arr, r) - count(arr, l - 1);
    }
}
