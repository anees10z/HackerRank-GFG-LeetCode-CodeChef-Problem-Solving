class Solution {
    public String trafficSignal(int timer) {
        if (timer == 0)
            return new String("Green");
        if (timer == 30)
            return new String("Orange");
        return (timer > 30 && timer <= 90) ? new String("Red") : new String("Invalid");
    }
}