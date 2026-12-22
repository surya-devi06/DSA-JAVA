import java.util.*;
//https://leetcode.com/problems/squares-of-a-sorted-array/description/


public class squares {
    public static void main(String[] args) {
        int[] arr = { -4, -1, 0, 3, 10 };
        int n = arr.length;
        // int i = 0;
        int left = 0, right = n - 1;
        // while (i < n) {

        // }
        List<Integer> res = new ArrayList<>();
        int mul = 0;
        for (int i = 0; i < n; i++) {
            mul = arr[i] * arr[i];
            res.add(mul);
        }
        
        int[] ans = new int[res.size()];
        for (int i = 0; i < res.size(); i++) {
            ans[i] = res.get(i);
        }

        Arrays.sort(ans);
        System.out.println(Arrays.toString(ans));
        
        // System.out.println(ans);
    }
}
