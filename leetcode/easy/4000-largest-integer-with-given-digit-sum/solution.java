class Solution {
    public static int sumDigits(int n) {
        int sum = 0;
        while (n > 0) {
            sum += n % 10;
            n /= 10;
        }
        return sum;
    }

    public int largestInteger(int n, int s) {
        if (s > 9 * n)
            return -1;
        if (s == 0)
            return 0;

        int max = Integer.MIN_VALUE;
        int pow = -1;
        int r = 0;
        for (int i = 0; i < n; i++) {
            pow++;
            r++;
        }
        int range = (int) Math.pow(10, r);
        for (int i = (int) Math.pow(10, pow); i < range; i++) {
            int sum = sumDigits(i);
            if (sum == s) {
                max = i;
            }
        }
        return max;
    }
}