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

	static int nodeCnt = 1000_000, cmdCnt;
	static int[] parent, counts;

	static int find(int x) {
		if (parent[x] == x) return x;
		return parent[x] = find(parent[x]);
	}

	static void union(int a, int b) {
		int rootA = find(a);
		int rootB = find(b);

		if (rootA != rootB) {
			parent[rootB] = rootA;
			counts[rootA] += counts[rootB];
		}
	}

	static boolean isConnected(int a, int b) {
		return find(a) == find(b);
	}

	public static void main(String[] args) throws IOException {
		// ют╥б
		cmdCnt = Integer.parseInt(br.readLine());

		parent = new int[nodeCnt + 1];
		counts = new int[nodeCnt + 1];
		for (int idx = 1; idx <= nodeCnt; idx++) {
			parent[idx] = idx;
			counts[idx] = 1;
		}

		for (int idx = 0; idx < cmdCnt; idx++) {
			st = new StringTokenizer(br.readLine());
			char cmd = st.nextToken().charAt(0);

			if (cmd == 'I') {
				int u = Integer.parseInt(st.nextToken());
				int v = Integer.parseInt(st.nextToken());
				union(u, v);
			} 
			else if (cmd == 'Q') {
				int num = Integer.parseInt(st.nextToken());
				sb.append(counts[find(num)] + "\n");
			}
		}

		bw.write(sb.toString());
		bw.flush();
		bw.close();
	}
}