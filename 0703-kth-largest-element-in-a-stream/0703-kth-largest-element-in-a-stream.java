class KthLargest {
    private final int k;
    private final PriorityQueue<Integer> minheap = new PriorityQueue<>();
    public KthLargest(int k, int[] nums) {
        this.k=k;
        for(int num:nums) add(num);
    }
    
    public int add(int val) {
        minheap.offer(val);
        if(minheap.size()>k) minheap.poll();
        return minheap.peek();
    }
}

/**
 * Your KthLargest object will be instantiated and called as such:
 * KthLargest obj = new KthLargest(k, nums);
 * int param_1 = obj.add(val);
 */