class Solution {
    public boolean isNStraightHand(int[] hand, int groupSize) {
        if (hand.length % groupSize != 0) return false;
        TreeMap<Integer, Integer> map = new TreeMap<>();
        for (int c : hand) map.merge(c, 1, Integer::sum);

        while (!map.isEmpty()) {
            int first = map.firstKey();
            for (int i = 0; i < groupSize; i++) {
                if (!map.containsKey(first + i)) return false;
                if (map.merge(first + i, -1, Integer::sum) == 0) map.remove(first + i);
            }
        }
        return true;
    }
}