class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        long lo = 1;
        long hi = 2_000_000_000L;

        long ab = lcm(a, b);
        long bc = lcm(b, c);
        long ac = lcm(a, c);
        long abc = lcm(ab, c);

        while (lo < hi) {
            long mid = lo + (hi - lo) / 2;
            long count = countUgly(mid, a, b, c, ab, bc, ac, abc);
            if (count < n) {
                lo = mid + 1;
            } else {
                hi = mid;
            }
        }

        return (int) lo;
    }

    private long countUgly(long x, long a, long b, long c, long ab, long bc, long ac, long abc) {
        return (x / a) + (x / b) + (x / c)
                - (x / ab) - (x / bc) - (x / ac)
                + (x / abc);
    }

    private long gcd(long x, long y) {
        while (y != 0) {
            long t = x % y;
            x = y;
            y = t;
        }
        return x;
    }

    private long lcm(long x, long y) {
        return (x / gcd(x, y)) * y;
    }
}