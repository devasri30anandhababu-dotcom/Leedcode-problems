class Solution {
    public int[] constructArray(int n, int k) {
        int odds = 0;
        int arr[] = new int[n];
        odds = k % 2 == 0 ? k / 2 - 1 : k / 2;
        int curr = n;
        int ind = 1;
        while (odds != 0) {
            arr[ind] = curr;
            curr--;
            ind += 2;
            odds--;
        }
        if (k % 2 == 0) {

            arr[n - 2] = curr;

        }
        curr = 1;
        for (int i = 0; i < n; i++) {
            if (arr[i] == 0) {
                arr[i] = curr;
                curr++;
            }
        }
        return arr;
    }
}
