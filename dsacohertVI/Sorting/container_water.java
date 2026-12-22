public class container_water {
    public static void main() {
        int[] height = { 1, 8, 6, 2, 5, 4,8, 3, 7 };
        int ans = con(height);
        System.out.println(ans);
        
    }
    
    private static int con(int [] height) {
        int n = height.length;
        int start = 0;
        int end = n - 1;
        int max = Integer.MIN_VALUE;
        while (start <= end) {

            int mid = start + (end - start) / 2;
            for (int i = mid + 1; i < n; i++) {
                if (height[mid] > max) {
                    max = mid;
                } 
                i++;
                
            }
            return max * max;
        }
        return -1;
    }
}
