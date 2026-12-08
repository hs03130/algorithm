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

	static int nodeCnt, queryCnt;
	static int[] parent;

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

		// ют╥б
		nodeCnt = Integer.parseInt(br.readLine());
		queryCnt = Integer.parseInt(br.readLine());

		parent = new int[nodeCnt + 1];
		for (int idx = 1; idx <= nodeCnt; idx++) {
			parent[idx] = idx;
		}

		for (int row = 1; row <= nodeCnt; row++) {
			st = new StringTokenizer(br.readLine());
			for (int col = 1; col <= nodeCnt; col++) {
				int edge = Integer.parseInt(st.nextToken());
				if (edge == 1) union(row, col);
			}
		}

		st = new StringTokenizer(br.readLine());
		int start = Integer.parseInt(st.nextToken());
		boolean flag = true;
		for (int idx = 1; idx < queryCnt; idx++) {
			int node = Integer.parseInt(st.nextToken());
			if (!isConnected(start, node)) {
				flag = false;
				break;
			}
		}

		if (flag) sb.append("YES");
		else sb.append("NO");

		bw.write(sb.toString());
		bw.flush();
		bw.close();
	}
}