class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        PriorityQueue<Map.Entry<Integer, Integer>> maxHeap = new PriorityQueue<>(
            Map.Entry.<Integer, Integer>comparingByValue().reversed()
        );
        Map<Integer, Integer> frequencyMap = new HashMap<>();
        for (int num : nums){
            frequencyMap.computeIfPresent(num, (key, value) -> value+1);
            frequencyMap.computeIfAbsent(num, key -> 1);
        }
        maxHeap.addAll(frequencyMap.entrySet());
        int[] result = new int[k];
        for (int i = 0; i < k; i++){
            result[i] = maxHeap.poll().getKey();
        }
        return result;
    }
}
