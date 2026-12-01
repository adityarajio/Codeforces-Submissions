import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class PerfectPermutations {
    public static void main(String[] args) throws IOException{
        BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(bf.readLine());
        StringBuilder sb = new StringBuilder();

        if(n%2!=0){
            sb.append(-1);
        }else{
            for(int i = 0; i < n; i++){
                if(i%2==0){
                    sb.append((i+2)).append(" ");
                }else{
                    sb.append(i).append(" ");
                }
            }
        }
        System.out.print(sb);

        bf.close();
    }
}
