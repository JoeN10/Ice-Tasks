import java.util.Scanner;

public class QuickChat {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // ---- Registration / Login ----
        System.out.println("=== QuickChat Login ===");

        // For demo: use hardcoded registered user
        // In a full app you'd register first; here we create the Login object directly
        Login login = null;

        System.out.print("Enter username: ");
        String username = scanner.nextLine();
        System.out.print("Enter password: ");
        String password = scanner.nextLine();

        // Simulate a registered user for testing (kyl_1 / Ch&&sec@ke99!)
        // In a real app these would come from a registration step
        login = new Login(username, password, "Kyle", "Smith");

        String loginResult = login.loginUser(username, password);

        if (!login.isLoggedIn()) {
            System.out.println("Access denied. " + loginResult);
            return;
        }

        System.out.println("\nWelcome to QuickChat.");

        // ---- Ask how many messages ----
        System.out.print("\nHow many messages would you like to send? ");
        int numMessages;
        try {
            numMessages = Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Invalid number. Exiting.");
            return;
        }

        // ---- Main Menu Loop ----
        boolean running = true;
        while (running) {
            System.out.println("\n--- Menu ---");
            System.out.println("1) Send Messages");
            System.out.println("2) Show recently sent messages");
            System.out.println("3) Quit");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    sendMessages(scanner, numMessages);
                    break;
                case "2":
                    System.out.println("Coming Soon.");
                    break;
                case "3":
                    running = false;
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }

    private static void sendMessages(Scanner scanner, int numMessages) {
        int sent = 0;

        while (sent < numMessages) {
            System.out.println("\n--- Message " + (sent + 1) + " of " + numMessages + " ---");

            // Get recipient
            String recipient = "";
            while (true) {
                System.out.print("Enter recipient cell number (with international code, max 10 chars): ");
                recipient = scanner.nextLine().trim();
                Message tempMsg = new Message(recipient, "test");
                String cellCheck = tempMsg.checkRecipientCell();
                // reset the static counter since this was a temp object
                // We validate before creating the real message
                if (cellCheck.equals("Cell phone number successfully captured.")) {
                    System.out.println(cellCheck);
                    break;
                } else {
                    System.out.println(cellCheck);
                }
            }

            // Get message text
            String messageText = "";
            while (true) {
                System.out.print("Enter your message (max 250 characters): ");
                messageText = scanner.nextLine();
                String lengthCheck = Message.checkMessageLength(messageText);
                if (lengthCheck.equals("Message ready to send.")) {
                    System.out.println("Message sent");
                    break;
                } else {
                    System.out.println("Please enter a message of less than 250 characters.");
                }
            }

            // Create the actual message
            Message msg = new Message(recipient, messageText);
            System.out.println("Message ID generated: " + msg.getMessageID());
            System.out.println("Message Hash: " + msg.getMessageHash());

            // Send/Store/Disregard
            String result = msg.SentMessage();
            System.out.println(result);

            if (result.equals("Message successfully sent.")) {
                // Display full message details
                System.out.println("\n--- Message Details ---");
                System.out.println(msg.displayMessage());
                sent++;
            } else if (result.equals("Message successfully stored.")) {
                sent++;
            } else {
                // Disregarded — don't count it, let user re-enter
                System.out.println("Message disregarded.");
            }
        }

        System.out.println("\nTotal messages sent: " + Message.returnTotalMessages());
        System.out.println("\n--- All Sent Messages ---");
        System.out.println(Message.printMessages());
    }
}
