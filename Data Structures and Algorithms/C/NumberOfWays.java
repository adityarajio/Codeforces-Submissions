import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class NumberOfWays {
    public static void main(String[] args) throws IOException{
        BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(bf.readLine());
        StringTokenizer st = new StringTokenizer(bf.readLine());
        int arr[] = new int[n];
        long sum = 0;
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i < n; i++){
            int temp = Integer.parseInt(st.nextToken());
            arr[i] = temp;
            sum += temp;
        }
        
        if(sum%3!=0 || n < 3){
            sb.append(0);
        }else{
            long tar = sum/3;
            long pre[] = new long[n];
            long s = 0;
            for(int i = 0; i < n; i++){
                s += arr[i];
                pre[i] += s;
            }

            long nTar = 0;
            long ways = 0;
            for(int i = 0; i < n-1; i++){
                if(pre[i]==2*tar){
                    ways+=nTar;
                }
                if(pre[i]==tar){
                    nTar++;
                }
            }
            sb.append(ways);
        }

        System.out.println(sb);
        
        
        bf.close();
    }
}
