package hackerExample;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
public class InputStreamBufferedReader {
    public static void main(String[] args) throws IOException {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));

                // Read an integer from the input
                int N = Integer.parseInt(bufferedReader.readLine().trim());

                System.out.println("You entered: " + N);
            }
        }



