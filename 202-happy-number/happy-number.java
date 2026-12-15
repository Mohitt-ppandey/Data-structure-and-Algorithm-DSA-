class Solution {
    public boolean isHappy(int n) {
        HashSet<Integer> set = new HashSet<>();
        while (n != 1 && !set.contains(n)) {
            set.add(n);
            int sqrSum = 0;
            while (n != 0) {
                int last = n % 10;
                sqrSum += last * last;
                n /= 10;
            }
            n = sqrSum;
        }
        return n == 1;
    }
}