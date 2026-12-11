class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i=0;i<nums.length;i++){
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
        }
        PriorityQueue<Integer> pq = new PriorityQueue<>((a,b) -> map.get(b) - map.get(a));
        for(int i : map.keySet()){
            pq.add(i);
        }
        int[] ans = new int[k];
        int idx = 0;
        while(k-- > 0){
            ans[idx++] = pq.poll();
        }
        return ans;
    }
}
