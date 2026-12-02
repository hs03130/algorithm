import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.StringTokenizer;

public class Main {
	static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
	static BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
	static StringBuilder sb = new StringBuilder();
	static StringTokenizer st;

	public static void main(String[] args) throws IOException {
		int ipCnt = Integer.parseInt(br.readLine());

		long minIp = Long.MAX_VALUE;
		long maxIp = Long.MIN_VALUE;
		
		for (int idx = 0; idx < ipCnt; idx++) {
			// IP주소를 32비트 정수로 변환
			long ip = 0;
			
			st = new StringTokenizer(br.readLine(), ".");
			while (st.hasMoreTokens()) {
				int subIp = Integer.parseInt(st.nextToken());
				ip = (ip << 8) | subIp;
			}

			minIp = Math.min(minIp, ip);
			maxIp = Math.max(maxIp, ip);
		}


		// 호스트 영역의 비트 수 계산
		// minIp와 maxIp를 XOR하여 서로 다른 비트는 1, 같은 비트는 0으로 표현
		long diff = minIp ^ maxIp;
		
		// XOR 결과에서 가장 왼쪽에 위치한 1이 시작되는 지점부터 호스트 영역으로 판단
		// Long은 64비트이므로 64에서 앞쪽의 0 개수를 빼면 호스트 비트 수 m이 됨
		int m = 64 - Long.numberOfLeadingZeros(diff);

		// 네트워크 마스크 (앞의 32-m 자리는 1로 채우고 뒤의 m자리는 0으로 채움)
		long mask = (0xFFFFFFFFL << m) & 0xFFFFFFFFL;

		// 네트워크 주소 (IP주소와 네트워크 마스크 AND 연산)
		long network = minIp & mask;

		// 정수로 표현된 마스크와 주소를 IP형태로 바꾸기
		sb.append(toIp(network) + "\n");
		sb.append(toIp(mask));

		bw.write(sb.toString());
		bw.flush();
		bw.close();
	}

	public static String toIp(long ip) {
		return ((ip >>> 24) & 0xFF) + "." + ((ip >>> 16) & 0xFF) + "." + ((ip >>> 8) & 0xFF) + "." + (ip & 0xFF);
	}

}