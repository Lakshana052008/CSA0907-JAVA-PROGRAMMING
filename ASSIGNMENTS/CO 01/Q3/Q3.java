public class Q3 {
    static int allocateSlot(boolean[] booked) {
        for (int i = 0; i < booked.length; i++) {
            if (booked[i]) continue;
            return i;
        }
        return -1;
    }

    // each patient is {priority, token}; returns the token to be seen next, or -1
    static int nextToken(int[][] queue) {
        if (queue.length == 0) return -1;
        int best = 0;
        for (int i = 1; i < queue.length; i++) {
            if (queue[i][0] < queue[best][0]
                    || (queue[i][0] == queue[best][0] && queue[i][1] < queue[best][1])) {
                best = i;
            }
        }
        return queue[best][1];
    }

    public static void main(String[] args) {
        System.out.println("free slot, {T,F,F}   : " + allocateSlot(new boolean[]{true, false, false}));
        System.out.println("free slot, all full  : " + allocateSlot(new boolean[]{true, true}));
        System.out.println("free slot, no slots  : " + allocateSlot(new boolean[0]));
        System.out.println("next, mixed priority : token " + nextToken(new int[][]{{4, 1}, {3, 2}, {1, 3}}));
        System.out.println("next, equal priority : token " + nextToken(new int[][]{{2, 8}, {2, 5}}));
        System.out.println("next, empty queue    : " + nextToken(new int[0][]));
    }
}
