class Solution {
    public int myAtoi(String s) {
        if (s == null || s.length() == 0) {
            return 0;
        }

        int i = 0;
        int len = s.length();

        while (i < len && s.charAt(i) == ' ') {
            i++;
        }

        if (i == len) {
            return 0;
        }

        int sign = 1;
        if (s.charAt(i) == '-') {
            sign = -1;
            i++;
        } else if (s.charAt(i) == '+') {
            i++;
        }

        long res = 0;
        while (i < len) {
            char c = s.charAt(i);
            if (c < '0' || c > '9') {
                break;
            }

            res = res * 10 + (c - '0');

            if (sign == 1 && res > Integer.MAX_VALUE) {
                return Integer.MAX_VALUE;
            }
            if (sign == -1 && -res < Integer.MIN_VALUE) {
                return Integer.MIN_VALUE;
            }

            i++;
        }

        return (int) (res * sign);
    }
}