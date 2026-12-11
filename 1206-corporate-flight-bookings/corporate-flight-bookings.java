
class Solution {
    public int[] corpFlightBookings(int[][] bookings, int n) {

        int[] arr = new int[n + 1];

        for (int i = 0; i < bookings.length; i++) {

            int start = bookings[i][0];
            int end = bookings[i][1];
            int seats = bookings[i][2];

            arr[start - 1] += seats;
            arr[end] -= seats;
        }

        int[] ans = new int[n];
        int sum = 0;

        for (int i = 0; i < n; i++) {
            sum += arr[i];
            ans[i] = sum;
        }

        return ans;
    }
}
