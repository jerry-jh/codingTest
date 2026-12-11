import java.util.*;

class Solution {
    public String solution(int[] numbers) {
        
        int len = numbers.length;
        String[] arr = new String[len];
        
        for(int i=0; i<len; i++){
            arr[i] = String.valueOf(numbers[i]);
        }
        
        Arrays.sort(arr, (a,b) -> (b+a).compareTo(a+b));
        
        
        String answer = "";
        
        if(arr[0].equals("0")) answer = "0"; 
        else answer= String.join("", arr);
        
        return answer;
    }
}