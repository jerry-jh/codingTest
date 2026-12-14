public class programmers {
}

class Solution {
    public String solution(String video_len, String pos, String op_start, String op_end, String[] commands) {
        String answer = "";
        int vl = toSec(video_len);
        int ps = toSec(pos);
        int os = toSec(op_start);
        int oe = toSec(op_end);
        
        String mm = "";
        String ss = "";
        
        if (ps >= os && ps <= oe) ps = oe;
        // ① 시작 위치 오프닝 체크만 루프 밖에서 한 번

        for (int i = 0; i < commands.length; i++) {
            if (commands[i].equals("next")) {
                ps = Math.min(ps + 10, vl);
            } // ② 이동 + 범위 보정을 한 줄로
            else {
                ps = Math.max(ps - 10, 0);
            }
            if (ps >= os && ps <= oe) ps = oe;
            // ③ 오프닝 체크는 else if 없이 따로
        }
        
        mm = String.valueOf(ps/60);
        ss = String.valueOf(ps%60);
        if(mm.length()==1){
            mm = "0"+mm;
        }
        if(ss.length()==1){
            ss = "0"+ss;
        }
        answer = mm + ":" + ss;
        return answer;
    }
    private int toSec(String s){
        int k = 0;
        k = Integer.valueOf(s.substring(0,2))*60 
            + Integer.valueOf(s.substring(3));
        return k;
    }
}