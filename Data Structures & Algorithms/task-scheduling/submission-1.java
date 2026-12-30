class Solution {
    public int leastInterval(char[] tasks, int n) {

        int[] freq = new int[26];
        for(char c : tasks) {
            freq[c-'A']+=1;
        }

        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        for(int i : freq) {
            if(i > 0) pq.offer(i);
        }
        int result= 0;
        while(!pq.isEmpty()) {
            List<Integer> temp = new ArrayList<>();
            int cycle = n+1;
            while (cycle>0 && !pq.isEmpty()) {
                int count = pq.poll();
                count--;
                if(count > 0) {
                    temp.add(count);
                }
                cycle--;
                result++;
            }

            if(!temp.isEmpty()){
                for(int t : temp) pq.offer(t);
                
            }
            if (!pq.isEmpty()){
                result+=cycle;
            }
        }
        return result;
        
    }
}
