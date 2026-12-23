class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> freq = new HashMap<>();
        for (int i =0;i<nums.length;i++){
            freq.put(nums[i], freq.getOrDefault(nums[i],0)+1);
        }
        PriorityQueue<Integer> pq = new PriorityQueue<>(
            (a,b)->Integer.compare(freq.get(b), freq.get(a))
        );
        pq.addAll(freq.keySet());
        int [] res = new int[k];
        for (int i =0;i<k;i++){
            res[i]=pq.poll();
        }
        return res;

    }
}
