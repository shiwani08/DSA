/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int ans = -1, i; 
        int mid = 0, upper = n, lower = 1;

        if(n == 1)
        return 1;

        while (lower < upper) {
            mid = lower + (upper - lower) / 2;
            if (isBadVersion(mid) == true)
            upper = mid;

            else 
            lower = mid + 1;
        }

        return lower;
    }
}