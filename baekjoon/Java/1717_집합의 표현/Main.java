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
		int nodeCnt, cmdCnt;
		st = new StringTokenizer(br.readLine());
		nodeCnt = Integer.parseInt(st.nextToken());
		cmdCnt = Integer.parseInt(st.nextToken());

		parent = new int[nodeCnt + 1];
		for (int idx = 1; idx <= nodeCnt; idx++) {
			parent[idx] = idx;
		}

		while (cmdCnt-- > 0) {
			st = new StringTokenizer(br.readLine());
			int type, a, b;
			type = Integer.parseInt(st.nextToken());
			a = Integer.parseInt(st.nextToken());
			b = Integer.parseInt(st.nextToken());

			// union
			if (type == 0) {
				union(a, b);
			}
			// find
			else {
				if (isConnected(a, b)) sb.append("YES\n");
				else sb.append("NO\n");
			}
		}

		bw.write(sb.toString());
		bw.flush();
		bw.close();
	}
}