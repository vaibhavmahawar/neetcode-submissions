class MedianFinder {
    PriorityQueue<Integer> small;
    PriorityQueue<Integer> large;

    public MedianFinder() {
        small = new PriorityQueue<>((a, b) -> b - a);
        large = new PriorityQueue<>((a, b) -> a - b);
    }
    
    public void addNum(int num) {
        small.offer(num);
        if (!small.isEmpty() && !large.isEmpty() &&
            small.peek() > large.peek()) {
            int val = small.poll();
            large.offer(val);
        }
        if (small.size() > large.size() + 1) {
            int val = small.poll();
            large.offer(val);
        }
        if (large.size() > small.size() + 1) {
            int val = large.poll();
            small.offer(val);
        }
    }
    
    public double findMedian() {
        if (small.size() > large.size()) {
            return small.peek();
        }
        if (large.size() > small.size()) {
            return large.peek();
        }
        return (small.peek() + (double) large.peek()) / 2;
    }
}