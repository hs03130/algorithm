import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.HashSet;
import java.util.StringTokenizer;

public class Main {
	static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
	static BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
	static StringTokenizer st;

	public static void main(String[] args) throws IOException {
		int trainCnt, cmdCnt;
        st = new StringTokenizer(br.readLine());
        trainCnt = Integer.parseInt(st.nextToken());
        cmdCnt = Integer.parseInt(st.nextToken());

        int[] trains = new int[trainCnt];
        
        while(cmdCnt-- > 0) {
            int cmd, train, seat;
            st = new StringTokenizer(br.readLine());
            cmd = Integer.parseInt(st.nextToken());
            train = Integer.parseInt(st.nextToken())-1;

            if (cmd == 1) { // train의 seat에 승차
                seat = Integer.parseInt(st.nextToken()) -1;
                trains[train] |= 1<<seat;
            } else if (cmd == 2) { // train의 seat 하차
                seat = Integer.parseInt(st.nextToken()) -1;
                trains[train] &= ~(1<<seat);
            } else if (cmd == 3) { // train 한칸씩 뒤로 이동
                trains[train] = (trains[train] << 1) & ((1 << 20) - 1);
            } else if (cmd == 4) { // train 한칸씩 앞으로 이동
                trains[train] >>= 1;
            }
        }

        HashSet<Integer> hs = new HashSet<>();
        
        for (int train : trains) {
            hs.add(train);
        }
        
        int answer = hs.size();

        bw.write(String.valueOf(answer));
		bw.flush();
		bw.close();
	}

}