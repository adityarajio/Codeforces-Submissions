import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class SwapAndDelete {
    public static void main(String[] args) throws IOException{
        BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(bf.readLine());
        while (t-- > 0) {
            String s = bf.readLine().trim();
            int o = 0;
            int z = 0;
            for(int i = 0; i < s.length(); i++){
                if(s.charAt(i)=='0') z++;
                else o++;
            }
            for(int i = 0; i < s.length(); i++){
                if(s.charAt(i)=='0'){
                    if(o==0) break;
                    o--;
                }
                else{
                    if(z==0) break;
                    z--;
                }
            }
            System.out.println(o+z);
        }
        bf.close();
    }
}
