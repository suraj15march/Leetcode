/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    int binarySearch(int low, int high) {
        int mid = high - (high - low) / 2;
        if (isBadVersion(mid))
            return binarySearch(low, mid - 1);
        if (isBadVersion(mid + 1))
            return mid + 1;
        return binarySearch(mid + 1, high);
    }

    // public int firstBadVersion(int n) {
    //     return binarySearch(1, n);
    // }

    public int firstBadVersion(int n) {
        int low = 1, high = n;
        while (low < high) {
            int mid = low + (high - low) / 2;
            if (isBadVersion(mid)) {
                high = mid;      // mid could be the first bad version
            } else {
                low = mid + 1;   // first bad version must be after mid
            }
        }
        return low;
    }
}