import java.util.*;

class Solution {
    public String predictPartyVictory(String senate) {
        int n = senate.length();
        Queue<Integer> rQ = new ArrayDeque<>();
        Queue<Integer> dQ = new ArrayDeque<>();

        for (int i = 0; i < n; i++) {
            if (senate.charAt(i) == 'R') {
                rQ.offer(i);
            } else {
                dQ.offer(i);
            }
        }

        while (!rQ.isEmpty() && !dQ.isEmpty()) {
            int r = rQ.poll();
            int d = dQ.poll();

       
            if (r < d) {
                rQ.offer(r + n);  
            } else {
                dQ.offer(d + n);  
            }
        }

        // Party with senators left wins
        return rQ.isEmpty() ? "Dire" : "Radiant";
    }
}
