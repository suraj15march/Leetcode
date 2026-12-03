class SeatManager {
    Queue<Integer>queue;
    boolean[] seats;
    int size;

    public SeatManager(int n) {
        queue = new PriorityQueue<>();
        seats = new boolean[100000];
        size = 0;
    }
    
    public int reserve() {
        if(!queue.isEmpty()){
            int a = queue.poll();
            seats[a] = true;
            return a;
        }
        seats[size] = true;
        size++;
        return size;
    }
    
    public void unreserve(int seatNumber) {
        queue.offer(seatNumber);
        seats[seatNumber] = false;
    }
}

/**
 * Your SeatManager object will be instantiated and called as such:
 * SeatManager obj = new SeatManager(n);
 * int param_1 = obj.reserve();
 * obj.unreserve(seatNumber);
 */