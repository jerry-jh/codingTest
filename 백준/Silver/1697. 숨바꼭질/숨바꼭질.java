import java.util.*;

class Main {
    public int solution(int n, int k) {
        int time = 0;
        Queue<Integer> q = new ArrayDeque<>();
        boolean[] ch = new boolean[100001];

        q.offer(n);
        ch[n] = true;

        while(!q.isEmpty()){
            int size = q.size();
            for(int i=0; i<size; i++){
                if(q.peek()==k) return time;
                else{
                    int[] dis = {-1, 1, q.peek()};
                    for(int j=0; j<3; j++){
                        int tmp = q.peek() + dis[j];
                        if(tmp >= 0 && tmp < 100001 && !ch[tmp]){
                            q.offer(tmp);
                            ch[tmp] = true;
                        }
                    }
                    q.poll();
                }
            }
            time++;
        }

        return -1;
    }

    public static void main(String[] args) {
        Main T = new Main();
        Scanner kb = new Scanner(System.in);
        int n = kb.nextInt();
        int k = kb.nextInt();
        System.out.print(T.solution(n, k));
    }
}