import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter out = new PrintWriter(System.out);
        String line = br.readLine();
        if (line != null) {
            int t = Integer.parseInt(line.trim());
            while (t-- > 0) {
                int n = Integer.parseInt(br.readLine().trim());
                StringTokenizer st = new StringTokenizer(br.readLine());
                int count = 0;
                for (int i = 0; i < n; i++) {
                    int d = Integer.parseInt(st.nextToken());
                    if (d >= 1000) {
                        count++;
                    }
                }
                out.println(count);
            }
        }
        out.flush();
        out.close();
    }
}
