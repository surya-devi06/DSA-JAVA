import java.util.*;
class Cyclic{
    public static void main(String[] args) {
        int[] num = { 2, 4, 1, 5, 3 };

        int n = num.length;
        int i = 0;
        while(i < n) {
            int current = num[i] -1 ;
            if (num[current] != num[i]) {
                swap(num, i, current);

            } else {
                i++;
            }
            
        }
        System.out.println(Arrays.toString(num));
    }
    
    private static void swap(int[] num, int ind1, int ind2) {
        int temp = num[ind1];
        num[ind1] = num[ind2];
        num[ind2] = temp;
    }

}