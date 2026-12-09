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

	static int nodeCnt, edgeCnt;
	static int[] parent;

	static int answer = 0;

	static int find(int x) {
		if (parent[x] == x) return x;
		return parent[x] = find(parent[x]);
	}

	static void union(int a, int b) {
		int rootA = find(a);
		int rootB = find(b);

		if (rootA != rootB) parent[rootB] = rootA;
	}

	static boolean isConnected(int a, int b) {
		return find(a) == find(b);
	}

	public static void main(String[] args) throws IOException {
		// 입력
		st = new StringTokenizer(br.readLine());
		nodeCnt = Integer.parseInt(st.nextToken());
		edgeCnt = Integer.parseInt(st.nextToken());

		parent = new int[nodeCnt + 1];
		for (int idx = 0; idx < nodeCnt; idx++) {
			parent[idx] = idx;
		}

		// 사이클 완성 여부 확인
		for (int idx = 0; idx < edgeCnt; idx++) {
			st = new StringTokenizer(br.readLine());
			int u = Integer.parseInt(st.nextToken());
			int v = Integer.parseInt(st.nextToken());

			if (answer != 0) continue;

			if (find(u) == find(v)) {
				answer = idx + 1;
				break;
			}

			union(u, v); // 선 긋기
		}

		bw.write(String.valueOf(answer));
		bw.flush();
		bw.close();
	}
}