import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayDeque;
import java.util.StringTokenizer;

public class Main {
	static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
	static BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
	static StringTokenizer st;

	static final int RED_TOMATO = 1, GREEN_TOMATO = 0;

	public static void main(String[] args) throws IOException {
		// 창고 크기 입력
		int[] sizes = new int[11]; 	// 각 차원의 크기
		int total = 1; 				// 전체 창고 칸 수
		st = new StringTokenizer(br.readLine());
		for (int idx = 0; idx < 11; idx++) {
			sizes[idx] = Integer.parseInt(st.nextToken());
			total *= sizes[idx];
		}

		// 11차원을 1차원 배열로 표현할때, 
		// 각 차원에서 인접한 칸으로 이동하기 위해 더하거나 뺄 인덱스 간격
		int[] stride = new int[11];
		stride[0] = 1;
		for (int idx = 1; idx < 11; idx++) {
			stride[idx] = stride[idx - 1] * sizes[idx - 1];
		}

		ArrayDeque<Integer> Q = new ArrayDeque<>();
		int[] board = new int[total];

		// 토마토 정보 입력
		int inputIdx = 0;
		while (inputIdx < total) {
			st = new StringTokenizer(br.readLine());
			while (st.hasMoreTokens()) {
				board[inputIdx] = Integer.parseInt(st.nextToken());
				if (board[inputIdx] == RED_TOMATO) Q.offer(inputIdx);
				inputIdx++;
			}
		}

		// BFS
		int day = 0;
		while (!Q.isEmpty()) {
			int size = Q.size();
			for (int s = 0; s < size; s++) {
				int cur = Q.poll();

				// 각 차원에서 인접한 칸 탐색
				for (int idx = 0; idx < 11; idx++) {
					int coor = (cur / stride[idx]) % sizes[idx]; // 현재 칸의 idx 차원 좌표

					// -1
					if (coor > 0) {
						int next = cur - stride[idx];
						if (board[next] == GREEN_TOMATO) {
							board[next] = RED_TOMATO;
							Q.offer(next);
						}
					}

					// +1
					if (coor < sizes[idx] - 1) {
						int next = cur + stride[idx];
						if (board[next] == GREEN_TOMATO) {
							board[next] = RED_TOMATO;
							Q.offer(next);
						}
					}
				}
			}

			if (!Q.isEmpty()) day++;
		}

		// 모든 토마토가 익었는지 확인
		for (int idx = 0; idx < total; idx++) {
			if (board[idx] == 0) day = -1;
		}

		bw.write(String.valueOf(day));
		bw.flush();
		bw.close();
	}
}


/*
 * 기본적으로 BFS 문제이며,
 * 핵심은 11차원 배열에서 각 차원별로 인접한 칸을 찾는 것이다.
 * 
 * 이를 위해 11차원 배열을 1차원 배열로 바꾸어 나타냈다. 
 * 
 * 	예시) m * n * o = 4 * 3 * 2
 * 
 * 		(m,n,o)
 * 
 * 		(0,0,0) (1,0,0) (2,0,0) (3,0,0)
 * 		(0,1,0) (1,1,0) (2,1,0) (3,1,0)
 * 		(0,2,0) (1,2,0) (2,2,0) (3,2,0)
 * 		(0,0,1) (1,0,1) (2,0,1) (3,0,1)
 * 		(0,1,1) (1,1,1) (2,1,1) (3,1,1)
 * 		(0,2,1) (1,2,1) (2,2,1) (3,2,1)
 * 
 * 
 * 1. stride
 * 
 * 	1차원 배열에서 각 차원별로 인접한 칸의 인덱스를 찾기 위한 값이다.
 * 
 * 	위 예시를 1차원 배열의 인덱스로 표현하면 다음과 같다.
 * 
 * 		 0  1  2  3
 * 		 4  5  6  7
 * 		 8  9 10 11
 * 		12 13 14 15
 * 		16 17 18 19
 * 		20 21 22 23
 * 
 * 	예를 들어 현재 5번 칸에 있다고 가정하면
 *  - m차원에서 +1에 위치한 칸은   6번 칸 (+1)
 *  - n차원에서 +1에 위치한 칸은   9번 칸 (+4)
 *  - o차원에서 +1에 위치한 칸은 17번 칸 (+12)
 *  
 *  이처럼 각 차원에서 +1 또는 -1 이동할 때 필요한 인덱스 간격이 stride이다.
 *  stride = {1, 4, 12}
 *  
 *  각 차원의 stride는 이전 차원까지의 크기를 모두 곱하여 계산한다.
 *   - stride[m]: 1
 *   - stride[n]: m
 *   - stride[o]: m * n
 *  
 *  2. coor
 *  
 *   현재 위치가 각 차원에서 몇 번째 좌표에 있는지를 나타낸다.
 *   
 *   1차원 배열의 인덱스 cur를 이용해 특정 차원의 좌표를 계산한다.
 *   
 *   	coor = (cur / stride[i]) % sizes[i]
 *   
 *   예를 들어 5번 칸의 좌표는 (1,1,0) 이므로
 *   m차원의 coor는 1이다.
 *   
 *   각 차원에서 이동할 수 있는 범위를 확인할 때 사용한다.
 *   
 *   - coor == 0 : -1 방향으로 이동 불가
 *   - coor == size[m]-1 : +1 방향으로 이동 불가
 *
 */
