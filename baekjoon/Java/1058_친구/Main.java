import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.StringTokenizer;

public class Main {
	static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
	static BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
	static StringTokenizer st;

	static int personCnt;
	static int[][] adj;
	static int[] counts;

	static int answer = 0;

	public static void main(String[] args) throws IOException {
		personCnt = Integer.parseInt(br.readLine());
		adj = new int[personCnt][personCnt];
		counts = new int[personCnt];

		for (int row = 0; row < personCnt; row++) {
			char[] line = br.readLine().toCharArray();
			for (int col = 0; col < personCnt; col++) {
				if (line[col] == 'Y') {
					adj[row][col] = 1;
					adj[col][row] = 1;
				}
			}
		}

		for (int row = 0; row < personCnt; row++) {
			for (int col = 0; col < personCnt; col++) {
				if (row == col) continue;

				// 流立 模备
				if (adj[row][col] == 1) {
					counts[row]++;
				}
				// 埃立 模备
				else {
					for (int mid = 0; mid < personCnt; mid++) {
						if (adj[row][mid] == 1 && adj[mid][col] == 1) {
							counts[row]++;
							break;
						}
					}
				}

				answer = Math.max(answer, counts[row]);
			}
		}

		bw.write(String.valueOf(answer));
		bw.flush();
		bw.close();
	}
}