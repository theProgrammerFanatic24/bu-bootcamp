import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
public class numbers {

    public static void main(String[] args) {

        String filetoread = "Numbers.txt";
         try (BufferedReader reader = new BufferedReader(new FileReader(filetoread))) {
            String line;
            int sum = 0;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
                int doublednumber = Integer.parseInt(line) *2;
                System.out.println("The double of "+line+ " is "+doublednumber);
                sum+=doublednumber;
                System.out.println("The total of the sums are " + sum);
            }

        } catch (IOException e) {
            System.out.println("Could not read file: " + e.getMessage());
        }

        
    }
}