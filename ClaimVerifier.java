package JavaProject;

import java.util.HashMap;

public class ClaimVerifier {

    public int calculateMatchScore(String itemDescription,
                                   String claimDescription) {

        String[] words = itemDescription.toLowerCase().split("\\s+");

        HashMap<String, Integer> wordMap = new HashMap<>();

        for (String word : words) {
            if (!word.isEmpty()) {
                wordMap.put(word, 1);
            }
        }

        int matchCount = 0;

        String claimText = claimDescription.toLowerCase();

        for (String word : wordMap.keySet()) {
            if (claimText.contains(word)) {
                matchCount++;
            }
        }

        if (wordMap.size() == 0) {
            return 0;
        }

        return (matchCount * 100) / wordMap.size();
    }

    public boolean verifyClaim(String itemDescription,
                               String claimDescription) {

        int score = calculateMatchScore(
                itemDescription, claimDescription);

        System.out.println("Matching Score: " + score + "%");

        return score >= 50;
    }
}