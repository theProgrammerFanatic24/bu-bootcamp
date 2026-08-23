import java.io.*;
import java.util.ArrayList;

public class GradeAnalyzer {

    public static void main(String[] args) {
        // Step 1: read scores from file

        String filetoread = "Scores.txt";
        ArrayList<Integer> listofscores = readScores(filetoread);
        // Step 2: calculate statistics
        double avg = calculateAverage(listofscores);

        /*
         * Write these directly in main (they do not need their own methods for this
         * exercise).
         * Initialize highest to Integer.MIN_VALUE and lowest to Integer.MAX_VALUE
         * Loop through the scores list and update both as you go.
         */

        int highest = Integer.MIN_VALUE;
        
        int lowest = Integer.MAX_VALUE;
        
        for (int score : listofscores) {
            if (score > highest) {
                

                highest = score;

                
            }
            if (score < lowest) {
                
                lowest = score;
                
            }

        }

        System.out.println("The Lowest score  is : " + lowest);
        System.out.println("The Highest score is : " + highest);

        writeReport(listofscores, avg, highest, lowest, "report.txt");

    }

    // Returns a list of valid scores read from the file
    public static ArrayList<Integer> readScores(String filename) {
        // your code here
        ArrayList<Integer> listofscores = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line = "";
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }
                try {
                    int scores = Integer.parseInt(line);
                    listofscores.add(scores);
                    
                } catch (NumberFormatException e) {
                    System.out.println("That is not a number: " + e.getMessage());
                    continue;
                }
            }
        } catch (IOException e) {
            System.out.println("Could not read file: " + e.getMessage());
            
    }
    return listofscores;
}

    // Returns the average of a list of scores, or 0.0 if the list is empty
    public static double calculateAverage(ArrayList<Integer> listofscores) {
        /*
         * If the scores list is empty, return 0.0 immediately.
         * Otherwise, loop through all scores and accumulate the total in a double
         * variable.
         * Return the total divided by scores.size()
         * Test this method by calling it from main with a small, hardcoded list before
         * connecting it to the file reader.
         */

        double avgScore = 0.0;

        if (listofscores.isEmpty()) {
            System.out.println("The File is Empty. Please enter a valid list of scores.");
            return 0.0;
            
        } else {

            double sum = 0.0;
            for (int score : listofscores) {
                int length = listofscores.size();
                sum += score;
                avgScore = sum / length;
            }

        }
        return avgScore;
    }

    // Writes and prints the report
    public static void writeReport(ArrayList<Integer> listofscores,
            double avg, int high, int low,
            String outputFile) {

             int countA=0; int countB=0; int countC=0;int countD=0;int countF =0;
        
        // Step 3: write and print report
        for (int score:listofscores){
            if(score>=90 && score<=100){
                
                countA++;

            }
            else if(score<=89 && score>=80){
                
                countB++;

            }
            else if(score<=79 && score>=70){
                
                countC++;

            }
            else if(score<=69 && score>=60){
                
                countD++;

            }
            else if(score<60){
                
                countF++;
            }
            else if(score>100 || score<0){
                System.out.println("The User has an invalid grade. Grade can not be greater than 100 or less than zero");
            }
            else{
                System.out.println("No Valid Scores were provided. Please provide a valid score.");
            }
        }
        System.out.println("=== Grade Analysis Report ===");
        System.out.println("Total scores processed: "+listofscores.size());
        System.out.println("Average score : "+ avg);
        System.out.println("The Lowest score is  : "+ low);
        System.out.println(" The Highest score is : "+high);
        System.out.println("----Grade Distribution ---- ");

        System.out.println("A (90-100) : " + countA);
        System.out.println("B (80-89) :  " + countB);
        System.out.println("C (70-79) : "+countC);
        System.out.println("D (60-69) : "+countD);
        System.out.println("F (below 60) : "+countF);

            
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(outputFile))) {
            writer.write("=== Grade Analysis Report ===");
            writer.newLine();
            writer.write("Total scores processed: "+listofscores.size());
            writer.newLine();
            writer.write("Average score : "+ avg);
            writer.newLine();
             writer.write("The Lowest score is  : "+ low);
            writer.newLine();
            writer.write(" The Highest score is : "+high);
            writer.newLine();
            writer.write("Grade Distribution : ");
            writer.newLine();
            writer.write("A (90-100) : " + countA );
            writer.newLine();
            writer.write("B (80-89) :  " + countB);
            writer.newLine();
            writer.write("C (70-79) : "+countC);
            writer.newLine();
            writer.write("D (60-69) : "+countD);
            writer.newLine();
            writer.write("F (below 60) : "+countF);
            writer.newLine();
        } catch (IOException e) {
            System.out.println("Could not write file: " + e.getMessage());
        }
    }
}
