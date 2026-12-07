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
	static StringBuilder sb = new StringBuilder();

	static int nodeCnt, edgeCnt, queryCnt;
	static int[] parent;

	static final int FRIEND = 1, NOT_FRIEND = 0;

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
		int testCase = Integer.parseInt(br.readLine());
		for (int test = 1; test <= testCase; test++) {
			sb.append("Scenario " + (test) + ":\n");

			// ют╥б
			nodeCnt = Integer.parseInt(br.readLine());
			edgeCnt = Integer.parseInt(br.readLine());

			parent = new int[nodeCnt + 1];
			for (int idx = 0; idx < nodeCnt; idx++) {
				parent[idx] = idx;
			}

			for (int idx = 0; idx < edgeCnt; idx++) {
				st = new StringTokenizer(br.readLine());
				int u = Integer.parseInt(st.nextToken());
				int v = Integer.parseInt(st.nextToken());
				union(u, v);
			}

			queryCnt = Integer.parseInt(br.readLine());
			for (int idx = 0; idx < queryCnt; idx++) {
				st = new StringTokenizer(br.readLine());
				int u = Integer.parseInt(st.nextToken());
				int v = Integer.parseInt(st.nextToken());
				
				if (isConnected(u, v)) sb.append(FRIEND + "\n");
				else sb.append(NOT_FRIEND + "\n");
			}

			if (test != testCase) sb.append("\n");
		}

		bw.write(sb.toString());
		bw.flush();
		bw.close();
	}
}