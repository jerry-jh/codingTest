import java.util.*;

class Solution {
    public int solution(int[] citations) {
        int answer = 0;
        int len = citations.length;
        
        for(int i=1; i<len+1; i++){
            int cnt = 0;
            for(int j=0; j<len; j++){
                if(citations[j]>=i) cnt++;
            }
            if(cnt>=i){
                answer = Math.max(answer, i);
            }
            
        }
        return answer;
    }
}