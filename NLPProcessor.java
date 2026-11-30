import java.util.*;

public class NLPProcessor {

    // Tokenization
    public String[] tokenize(String input) {

        input = input.toLowerCase();

        // Remove punctuation
        input = input.replaceAll("[^a-zA-Z0-9\\s]", "");

        // Split sentence into words
        return input.trim().split("\\s+");
    }

    // Basic stemming
    public String stem(String word) {

        if (word.length() <= 3) {
            return word;
        }

        if (word.endsWith("ing")) {
            return word.substring(0, word.length() - 3);
        }

        if (word.endsWith("ed")) {
            return word.substring(0, word.length() - 2);
        }

        if (word.endsWith("es")) {
            return word.substring(0, word.length() - 2);
        }

        if (word.endsWith("s")) {
            return word.substring(0, word.length() - 1);
        }

        return word;
    }

    // Keyword extraction
    public List<String> extractKeywords(String[] words) {

        List<String> keywords = new ArrayList<>();

        String[] stopWords = {
            "the", "is", "am", "are", "a", "an",
            "what", "who", "where", "when", "why",
            "how", "can", "you", "i", "me",
            "to", "of", "in", "on", "for",
            "and", "or", "do", "does"
        };

        for (String word : words) {

            boolean isStopWord = false;

            for (String stopWord : stopWords) {

                if (word.equals(stopWord)) {
                    isStopWord = true;
                    break;
                }
            }

            if (!isStopWord && word.length() > 2) {
                keywords.add(word);
            }
        }

        return keywords;
    }

    // Complete NLP processing
    public List<String> processInput(String input) {

        // Step 1: Tokenization
        String[] tokens = tokenize(input);

        // Step 2: Stemming
        List<String> stemmedWords = new ArrayList<>();

        for (String token : tokens) {
            stemmedWords.add(stem(token));
        }

        // Step 3: Keyword extraction
        return extractKeywords(stemmedWords.toArray(new String[0]));
    }
}