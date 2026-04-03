

class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();

        // count frequency
        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        // convert keys to list
        List<Integer> list = new ArrayList<>(map.keySet());

        // sort by frequency (descending)
        Collections.sort(list, (a, b) -> map.get(b) - map.get(a));

        // take top k
        int[] result = new int[k];
        for (int i = 0; i < k; i++) {
            result[i] = list.get(i);
        }

        return result;
    }
}