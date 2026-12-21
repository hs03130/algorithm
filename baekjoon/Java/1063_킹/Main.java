import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.HashMap;
import java.util.StringTokenizer;

public class Main {
	static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
	static BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
	static StringTokenizer st;
	static StringBuilder sb = new StringBuilder();

	static int cmdCnt;
	static int[] king, stone;
	static HashMap<String, Integer> map;

	static final int X = 0, Y = 1, BOARD_SIZE = 8;
	static final int[] dx = { 1, -1, 0, 0, 1, -1, 1, -1 };
	static final int[] dy = { 0, 0, -1, 1, 1, 1, -1, -1 };

	static int[] changeCoordi(String coordinate) {
		int x = coordinate.charAt(0) - 'A';
		int y = coordinate.charAt(1) - '0' - 1;

		return new int[] { x, y };
	}

	static String changeCoordi(int x, int y) {
		char strX = (char) ('A' + x);
		return strX + String.valueOf(y + 1);
	}

	public static void main(String[] args) throws IOException {
		map = new HashMap<>();
		map.put("R", 0);
		map.put("L", 1);
		map.put("B", 2);
		map.put("T", 3);
		map.put("RT", 4);
		map.put("LT", 5);
		map.put("RB", 6);
		map.put("LB", 7);

		st = new StringTokenizer(br.readLine());

		king = changeCoordi(st.nextToken());
		stone = changeCoordi(st.nextToken());
		cmdCnt = Integer.parseInt(st.nextToken());

		while (cmdCnt-- > 0) {
			String cmd = br.readLine();

			int idx = map.get(cmd);
			int nkx = king[X] + dx[idx];
			int nky = king[Y] + dy[idx];

			// 킹이 체스판 밖으로 나갈 경우 무시
			if (nkx < 0 || nkx >= BOARD_SIZE || nky < 0 || nky >= BOARD_SIZE) continue;

			// 돌과 같은 곳으로 이동할때는, 같은 방향으로 돌 이동
			if (nkx == stone[X] && nky == stone[Y]) {
				int nsx = stone[X] + dx[idx];
				int nsy = stone[Y] + dy[idx];

				// 돌이 체스판 밖으로 나갈 경우 무시
				if (nsx < 0 || nsx >= BOARD_SIZE || nsy < 0 || nsy >= BOARD_SIZE) continue;

				// 돌 이동
				stone[X] = nsx;
				stone[Y] = nsy;
			}

			// 킹 이동
			king[X] = nkx;
			king[Y] = nky;
		}

		sb.append(changeCoordi(king[X], king[Y]) + "\n");
		sb.append(changeCoordi(stone[X], stone[Y]) + "\n");

		bw.write(sb.toString());
		bw.flush();
		bw.close();
	}
}