package BinarySearch;

public class Solution69 {
    public Double mySqrt(int x) {
        Double r = x + 1.0;
        Double l = 0.0;
        while (r - l > 0.00001) {
            Double i = (l + r) / 2;
            if (good(Double.parseDouble(String.valueOf(x)), i)) {
                l = i;
            }
            else {
                r = i;
            }
        }
        return l;
    }
    public boolean good(Double x, Double i) {
        return x - (i * i) > 0.0001 ;
    }

    public static void main(String[] args) {
        Solution69 s = new Solution69();
        System.out.println(s.mySqrt(1000000000) + " " + Math.sqrt(1000000000));
    }
}
