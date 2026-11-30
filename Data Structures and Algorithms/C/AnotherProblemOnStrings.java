import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class AnotherProblemOnStrings {
    public static void main(String[] args) throws IOException {
        BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
        int k = Integer.parseInt(bf.readLine());
        String s = bf.readLine();
        int n = s.length();
        StringBuilder sb = new StringBuilder();
        if (k > n) {
            sb.append(0);
        } else {
            long pos = 0;
            int count = 0;
            int freq[] = new int[n+1];
            freq[0] = 1;
            for(int j = 0; j < n; j++){
                if(s.charAt(j)=='1') count++;
                if(count >= k){
                    pos += freq[count-k];
                }
                freq[count]++;
            }
            sb.append(pos);
        }
        System.out.println(sb);
        bf.close();
    }
}