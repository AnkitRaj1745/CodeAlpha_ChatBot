import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ChatBotGUI extends JFrame implements ActionListener {

    JTextArea chatArea;
    JTextField inputField;
    JButton sendButton;

    public ChatBotGUI() {

        setTitle("AI ChatBot");
        setSize(500, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        chatArea = new JTextArea();
        chatArea.setEditable(false);

        JScrollPane scrollPane = new JScrollPane(chatArea);

        inputField = new JTextField();

        sendButton = new JButton("Send");
        sendButton.addActionListener(this);

        JPanel panel = new JPanel(new BorderLayout());
        panel.add(inputField, BorderLayout.CENTER);
        panel.add(sendButton, BorderLayout.EAST);

        add(scrollPane, BorderLayout.CENTER);
        add(panel, BorderLayout.SOUTH);

        setVisible(true);

        chatArea.append("Bot: Hello! I am your AI ChatBot.\n");
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        String userText = inputField.getText();

        chatArea.append("You: " + userText + "\n");

        String response = getBotResponse(userText);

        chatArea.append("Bot: " + response + "\n");

        inputField.setText("");
    }

    public String getBotResponse(String message) {

        message = message.toLowerCase();

        if(message.contains("hello")) {
            return "Hi! How can I help you?";
        }
        else if(message.contains("java")) {
            return "Java is a powerful programming language.";
        }
         else if(message.contains("are you")) {
             return "I am an AI ChatBot created in Java.";
        }
        else if(message.contains("bye")) {
            return "Goodbye! Have a nice day.";
        }
        else if(message.contains("time")) {
            return java.time.LocalTime.now().toString();
        }
        else {
            return "Sorry, I don't understand.";
        }
    }

    public static void main(String[] args) {
        new ChatBotGUI();
    }
}
