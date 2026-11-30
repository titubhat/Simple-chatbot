import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class Chatbot extends JFrame {

    private JTextArea chatArea;
    private JTextField inputField;
    private JButton sendButton;
    private JButton clearButton;

    private NLPProcessor nlpProcessor;
    private RuleEngine ruleEngine;

    public Chatbot() {

        // Create NLP and Rule Engine objects
        nlpProcessor = new NLPProcessor();
        ruleEngine = new RuleEngine();

        // Window settings
        setTitle("Simple AI Chatbot");
        setSize(700, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Main panel
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(
                BorderFactory.createEmptyBorder(10, 10, 10, 10)
        );

        // Chat area
        chatArea = new JTextArea();
        chatArea.setEditable(false);
        chatArea.setFont(new Font("Arial", Font.PLAIN, 16));
        chatArea.setLineWrap(true);
        chatArea.setWrapStyleWord(true);

        JScrollPane scrollPane = new JScrollPane(chatArea);

        // Input field
        inputField = new JTextField();
        inputField.setFont(new Font("Arial", Font.PLAIN, 16));

        // Send button
        sendButton = new JButton("Send");

        // Clear button
        clearButton = new JButton("Clear");

        // Bottom panel
        JPanel bottomPanel = new JPanel(new BorderLayout(10, 10));

        bottomPanel.add(clearButton, BorderLayout.WEST);
        bottomPanel.add(inputField, BorderLayout.CENTER);
        bottomPanel.add(sendButton, BorderLayout.EAST);

        // Add components
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        add(mainPanel);

        // Welcome message
        chatArea.append(
                "Bot: Hello! Welcome to Simple AI Chatbot.\n"
        );

        chatArea.append(
                "Bot: You can ask me about Java, AI, NLP, Machine Learning, etc.\n"
        );

        chatArea.append(
                "Bot: Type 'bye' to end the conversation.\n\n"
        );

        // Send button action
        sendButton.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                sendMessage();
            }
        });

        // Enter key action
        inputField.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                sendMessage();
            }
        });

        // Clear button action
        clearButton.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                chatArea.setText("");
            }
        });

        // Show window
        setVisible(true);
    }

    // Send message
    private void sendMessage() {

        String userInput = inputField.getText().trim();

        // Don't process empty input
        if (userInput.isEmpty()) {
            return;
        }

        // Display user message
        chatArea.append("You: " + userInput + "\n");

        // NLP processing
        List<String> keywords =
                nlpProcessor.processInput(userInput);

        // Rule-based response
        String response =
                ruleEngine.getResponse(userInput, keywords);

        // Display bot response
        chatArea.append("Bot: " + response + "\n\n");

        // Clear input box
        inputField.setText("");

        // Scroll to bottom
        chatArea.setCaretPosition(
                chatArea.getDocument().getLength()
        );

        // Exit chatbot
        String lowerInput = userInput.toLowerCase();

        if (lowerInput.equals("bye") ||
            lowerInput.equals("goodbye") ||
            lowerInput.equals("exit") ||
            lowerInput.equals("quit")) {

            JOptionPane.showMessageDialog(
                    this,
                    "Thank you for chatting!\nGoodbye!"
            );

            System.exit(0);
        }
    }
}