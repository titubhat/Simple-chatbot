import java.util.HashMap;
import java.util.Map;

public class ResponseDatabase {

    private Map<String, String> responses;

    public ResponseDatabase() {

        responses = new HashMap<>();

        // Greetings
        responses.put("hello", "Hello! How can I help you?");
        responses.put("hi", "Hi! Nice to meet you.");
        responses.put("hey", "Hey! How can I help you?");

        // Basic questions
        responses.put("name", "I am SimpleBot, a rule-based chatbot created using Java.");
        responses.put("how are you", "I am doing great! Thank you for asking.");
        responses.put("who are you", "I am SimpleBot. I can answer basic questions using predefined rules.");

        // AI
        responses.put("artificial intelligence",
                "Artificial Intelligence (AI) is a technology that enables machines to perform tasks that normally require human intelligence.");

        responses.put("machine learning",
                "Machine Learning is a branch of AI that allows computers to learn from data.");

        // NLP
        responses.put("nlp",
                "NLP stands for Natural Language Processing. It helps computers understand and process human language.");

        responses.put("natural language processing",
                "Natural Language Processing is a field of AI that helps computers understand human language.");

        // Java
        responses.put("java",
                "Java is a high-level, object-oriented and platform-independent programming language.");

        // Chatbot
        responses.put("chatbot",
                "A chatbot is a software program that communicates with users and provides responses.");

        // Database
        responses.put("database",
                "A database is an organized collection of data that can be easily stored, accessed and managed.");

        // Algorithm
        responses.put("algorithm",
                "An algorithm is a step-by-step procedure used to solve a particular problem.");

        // Programming
        responses.put("programming",
                "Programming is the process of writing instructions that a computer can understand and execute.");

        // College
        responses.put("college",
                "College is a place where students learn academic and professional skills.");

        // Thanks
        responses.put("thank",
                "You're welcome! Happy to help.");

        // Goodbye
        responses.put("bye",
                "Goodbye! Have a nice day!");
    }

    public String getResponse(String keyword) {

        return responses.get(keyword);
    }
}