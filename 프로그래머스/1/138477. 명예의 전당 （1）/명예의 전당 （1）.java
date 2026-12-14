import java.util.*;

class Solution {
    public int[] solution(int k, int[] score) {
        
        int len = score.length;
        int[] answer = new int[len];
        
        PriorityQueue<Integer> pq = new PriorityQueue<>();
    
        /* for(int i=0; i<k; i++){
            pq.offer(score[i]);
            answer[i] = pq.peek();
        }
        for(int i=k; i<len; i++){
            pq.offer(score[i]);
            pq.poll();
            answer[i] = pq.peek();
        }
        */
        for (int i = 0; i < len; i++) {
            pq.offer(score[i]);
            if (pq.size() > k) pq.poll();
            // k개 넘으면 제일 작은 거 버리기
            answer[i] = pq.peek();
        }
        return answer;
    }
}