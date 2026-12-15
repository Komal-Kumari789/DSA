class Solution {
    public int primePalindrome(int n) {
        if (n <= 11) {
            int[] arr = {2, 3, 5, 7, 11};
            for (int x : arr) {
                if (x >= n) return x;
            }
        }

        int len = String.valueOf(n).length();

        if (len % 2 == 0) {
            len++;
        }

        while (true) {
            int start = (int) Math.pow(10, len / 2);
            int end = (int) Math.pow(10, (len + 1) / 2);

            long prefix = Math.max(start, n / (long) Math.pow(10, len / 2));

            for (; prefix < end; prefix++) {
                long num = prefix;
                long temp = prefix / 10;

                while (temp > 0) {
                    num = num * 10 + temp % 10;
                    temp /= 10;
                }

                if (num >= n && isPrime((int) num)) {
                    return (int) num;
                }
            }

            len += 2;
            n = (int) Math.pow(10, len - 1);
        }
    }

    public boolean isPrime(int n) {
        if (n < 2) return false;

        for (int i = 2; i <= n / i; i++) {
            if (n % i == 0) return false;
        }

        return true;
    }
}