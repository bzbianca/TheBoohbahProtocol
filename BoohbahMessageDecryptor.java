import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

/**
 * Boohbah Message Decryptor
 * 
 * STORY: The Boohbah have intercepted a secret message from an unknown enemy.
 * Intelligence suggests it's encrypted with a Caesar cipher (shift unknown).
 * Your mission: Read the encrypted message, decrypt it, and write the 
 * decrypted message to a file. Then determine who is attacking!
 */
public class BoohbahMessageDecryptor {
    
    /**
     * Decrypts a Caesar cipher encrypted message by shifting each letter back by the given shift amount.
     * Non-letter characters remain unchanged.
     * 
     * @param encrypted the encrypted message
     * @param shift the number of positions to shift back
     * @return the decrypted message
     */
    public static String decrypt(String encrypted, int shift) {
        StringBuilder decrypted = new StringBuilder();
        
        for (char c : encrypted.toCharArray()) {
            if (Character.isLetter(c)) {
                if (Character.isUpperCase(c)) {
                    // Shift uppercase letters back by the given amount
                    char shifted = (char) (c - shift);
                    if (shifted < 'A') {
                        shifted = (char) (shifted + 26); // Wrap around
                    }
                    decrypted.append(shifted);
                } else {
                    // Shift lowercase letters back by the given amount
                    char shifted = (char) (c - shift);
                    if (shifted < 'a') {
                        shifted = (char) (shifted + 26); // Wrap around
                    }
                    decrypted.append(shifted);
                }
            } else {
                // Keep non-letter characters as-is
                decrypted.append(c);
            }
        }
        
        return decrypted.toString();
    }
    
    public static void main(String[] args) {
        // TODO: Declare variables for file paths
        String inputFile = "C:\\Users\\bzbaccay\\IdeaProjects\\TheBoohbahProtocol\\src\\encrypted_message.txt";
        String outputFile = "decrypted_message.txt";
        
        // TODO: Try-with-resources block to handle IOException
        // Include file operations within the try parentheses so resources are automatically closed
        try (BufferedReader reader = new BufferedReader(new FileReader(inputFile))) {
        
            // TODO: Read the encrypted message from the file (one line)
            String encryptedMessage = reader.readLine();
            
            // TODO: Try different shift values (0-25) until you find a decryption that makes sense
            // Loop through possible shift values and print each decryption attempt
            // When you find one that looks like a real message, note the shift value!
            int shiftValue = -1;
            while (shiftValue < 26) {
                shiftValue += 1;
                StringBuilder decryptedMessage = new StringBuilder();
                for (char character : encryptedMessage.toCharArray()) { // used AI for help
                    int originalLetter = character - 'A';
                    int newLetter = (originalLetter - shiftValue + 26) % 26;
                    char decryptedLetter = (char) (newLetter + 'A');
                    decryptedMessage.append(decryptedLetter);
                }
                //System.out.println(decryptedMessage);
            }
            
            // Once you've identified the correct shift value, use it to decrypt the message
            int correctShift = 3;
            String decryptedMessage = decrypt(encryptedMessage, correctShift);
            
            // TODO: Write the decrypted message to the output file
            try(FileWriter writer = new FileWriter(outputFile)) {
                writer.write(decryptedMessage);

                // TODO: Display results to console
                System.out.println("=== BOOHBAH INTELLIGENCE REPORT ===");
                System.out.println("Encrypted message: " + encryptedMessage);
                System.out.println("Decrypted message: " + decryptedMessage);
                System.out.println("Decrypted message saved to: decrypted_message.txt");
                System.out.println("STATUS: THREAT IDENTIFIED!");
            }
        } catch (IOException e) {
            // TODO: Handle the IOException appropriately
            System.out.println("Something went wrong.");
        }
    }
}
