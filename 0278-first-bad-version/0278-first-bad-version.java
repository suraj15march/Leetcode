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

    public int firstBadVersion(int n) {
        return binarySearch(1, n);
    }
}