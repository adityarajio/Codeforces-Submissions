import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class IIyaAndQueries {
    public static void main(String[] args) throws IOException{
        BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
        String s = bf.readLine().trim();
        int m = Integer.parseInt(bf.readLine());

        int n = s.length();
        int pre[] = new int[n];
        for(int i = 1; i < n; i++){
            pre[i] = pre[i-1] + (s.charAt(i)==s.charAt(i-1)?1:0);
        }
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i < m; i++){
            StringTokenizer st = new StringTokenizer(bf.readLine());
            int l = Integer.parseInt(st.nextToken()) - 1;
            int r = Integer.parseInt(st.nextToken()) - 1;
            sb.append(pre[r]-pre[l]).append("\n");
        }

        System.out.print(sb);

        bf.close();
    }
}
