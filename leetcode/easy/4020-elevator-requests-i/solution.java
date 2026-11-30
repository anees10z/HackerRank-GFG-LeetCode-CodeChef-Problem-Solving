class Solution {
    public int elevatorRequests(int n, int[] requests) {
        int seconds = 0;
        int currFloor = 0;
        for (int req : requests) {
            seconds += Math.abs(req - currFloor);
            currFloor = req;
        }
        return seconds;
    }
}
