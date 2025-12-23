package BasicProgram;

import java.util.*;

public class MostCommonWebsite {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int N = Integer.parseInt(scanner.nextLine()); // Read number of website names
        Map<String, Integer> frequencyMap = new TreeMap<>(); // TreeMap to maintain alphabetical order
        
        // Read website names and count occurrences
        for (int i = 0; i < N; i++) {
            String website = scanner.nextLine();
            frequencyMap.put(website, frequencyMap.getOrDefault(website, 0) + 1);
        }
        
        // Find the website with the highest frequency
        String mostCommonWebsite = "";
        int maxCount = 0;
        
        for (Map.Entry<String, Integer> entry : frequencyMap.entrySet()) {
            if (entry.getValue() > maxCount) {
                maxCount = entry.getValue();
                mostCommonWebsite = entry.getKey();
            }
        }
        
        // Output the most common website
        System.out.println(mostCommonWebsite);
        scanner.close();
    }
}


