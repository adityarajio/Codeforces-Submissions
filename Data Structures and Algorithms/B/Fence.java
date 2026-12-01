import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Fence {
    public static void main(String[] args) throws IOException{
        BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(bf.readLine());
        StringBuilder sb = new StringBuilder();
        int n = Integer.parseInt(st.nextToken());
        int k = Integer.parseInt(st.nextToken());
        st = new StringTokenizer(bf.readLine());
        int pre[] = new int[n+1];
        for(int i=0; i < n; i++){
            int temp = Integer.parseInt(st.nextToken());
            pre[i+1] = pre[i] + temp;
        }
        int iHeight = Integer.MAX_VALUE;
        int idx = 0;

        for(int i = 0; i <= n-k; i++){
            int tHeight = pre[i+k]-pre[i];
            if(tHeight<iHeight){
                iHeight = tHeight;
                idx = i;
            }
        }
        sb.append((idx+1));
        System.out.println(sb);

        bf.close();
    }
}
