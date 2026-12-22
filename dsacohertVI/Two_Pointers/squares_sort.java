//https://leetcode.com/problems/squares-of-a-sorted-array/description/
import java.util.*;
public class squares_sort {
    public static void main(String[] args) {
        int[] nums = { -7, -3, 2, 3, 11 };
        int n = nums.length;
        int left = 0;
        int right = n - 1;
        int[] ans = new int[n];
        for (int i = n - 1; i >= 0; i--) {
            if (Math.abs(nums[left]) < Math.abs(nums[right])) {
                ans[i] = nums[left] * nums[left];
                left++;
            } else {
                ans[i] = nums[right] * nums[right];
                right--;
            }
        }
        Arrays.sort(ans);
        System.out.println(Arrays.toString(ans));
    }
}
