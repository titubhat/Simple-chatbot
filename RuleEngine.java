import java.util.List;

public class RuleEngine {

    private ResponseDatabase database;

    public RuleEngine() {
        database = new ResponseDatabase();
    }

    public String getResponse(String input, List<String> keywords) {

        String text = input.toLowerCase().trim();

        // Rule 1: Greetings
        if (text.matches(".*\\b(hi|hello|hey)\\b.*")) {
            return database.getResponse("hello");
        }

        // Rule 2: How are you
        if (text.contains("how are you")) {
            return database.getResponse("how are you");
        }

        // Rule 3: Name / Introduction
        if (text.contains("your name") ||
            text.contains("who are you")) {
            return database.getResponse("name");
        }

        // Rule 4: Goodbye
        if (text.matches(".*\\b(bye|goodbye|exit|quit)\\b.*")) {
            return database.getResponse("bye");
        }

        // Rule 5: Thank you
        if (text.contains("thank")) {
            return database.getResponse("thank");
        }

        // Rule 6: Artificial Intelligence
        if (text.contains("artificial intelligence") ||
            text.matches(".*\\bai\\b.*")) {
            return database.getResponse("artificial intelligence");
        }

        // Rule 7: Machine Learning
        if (text.contains("machine learning") ||
            (keywords.contains("machine") &&
             keywords.contains("learn"))) {
            return database.getResponse("machine learning");
        }

        // Rule 8: NLP
        if (text.contains("nlp") ||
            text.contains("natural language processing")) {
            return database.getResponse("nlp");
        }

        // Rule 9: Java
        if (text.matches(".*\\bjava\\b.*")) {
            return database.getResponse("java");
        }

        // Rule 10: Chatbot
        if (text.contains("chatbot") ||
            text.contains("chat bot")) {
            return database.getResponse("chatbot");
        }

        // Rule 11: Database
        if (text.contains("database")) {
            return database.getResponse("database");
        }

        // Rule 12: Algorithm
        if (text.contains("algorithm")) {
            return database.getResponse("algorithm");
        }

        // Rule 13: Programming
        if (text.contains("programming") ||
            text.contains("program")) {
            return database.getResponse("programming");
        }

        // Rule 14: College
        if (text.contains("college")) {
            return database.getResponse("college");
        }

        // Rule 15: Weather
        if (text.contains("weather")) {
            return "I cannot provide live weather information, but you can check a weather application.";
        }

        // Rule 16: Help
        if (text.contains("help") ||
            text.contains("what can you do")) {
            return "I can answer questions about Java, AI, Machine Learning, NLP, Chatbots, Algorithms and Databases.";
        }

        // No matching rule
        return "Sorry, I don't understand your question. Please try asking something else.";
    }
}