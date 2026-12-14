import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.StringTokenizer;

public class Main {
	static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
	static BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
	static StringTokenizer st;
	static StringBuilder sb = new StringBuilder();

	static int nodeCnt, queryCnt;
	static int[] parent;
	static ArrayList<Tree> trees;

	static class Tree implements Comparable<Tree> {
		int num, start, end, y;

		public Tree(int num, int start, int end, int y) {
			this.num = num;
			this.start = start;
			this.end = end;
			this.y = y;
		}

		@Override
		public int compareTo(Tree o) {
			if (this.start == o.start) return Integer.compare(this.end, o.end);
			return Integer.compare(this.start, o.start);
		}
	}

	static int find(int x) {
		if (parent[x] == x) return x;
		return parent[x] = find(parent[x]);
	}

	static void union(int a, int b) {
		int rootA = find(a);
		int rootB = find(b);

		if (rootA != rootB) parent[rootB] = rootA;
	}

	public static void main(String[] args) throws IOException {
		// ют╥б
		st = new StringTokenizer(br.readLine());
		nodeCnt = Integer.parseInt(st.nextToken());
		queryCnt = Integer.parseInt(st.nextToken());

		parent = new int[nodeCnt + 1];
		for (int idx = 1; idx <= nodeCnt; idx++) {
			parent[idx] = idx;
		}

		trees = new ArrayList<>();
		for (int idx = 0; idx < nodeCnt; idx++) {
			st = new StringTokenizer(br.readLine());
			int start = Integer.parseInt(st.nextToken());
			int end = Integer.parseInt(st.nextToken());
			int y = Integer.parseInt(st.nextToken());
			trees.add(new Tree(idx + 1, start, end, y));
		}

		Collections.sort(trees);

		int treeLen = trees.size();
		for (int from = 0; from < treeLen; from++) {
			for (int to = from + 1; to < treeLen; to++) {
				Tree u = trees.get(from);
				Tree v = trees.get(to);
				
				if (v.start <= u.end) union(u.num, v.num);
				else break;
			}
		}

		for (int idx = 0; idx < queryCnt; idx++) {
			st = new StringTokenizer(br.readLine());
			int u = Integer.parseInt(st.nextToken());
			int v = Integer.parseInt(st.nextToken());

			if (find(u) == find(v)) sb.append("1\n");
			else sb.append("0\n");
		}

		bw.write(sb.toString());
		bw.flush();
		bw.close();
	}
}