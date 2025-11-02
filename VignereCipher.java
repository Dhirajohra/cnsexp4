import java.util.Scanner;

class VigenereCipher {

    static String generateKey(String text, String keyword) {
        StringBuilder key = new StringBuilder();
        int keywordIndex = 0;
        
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (Character.isLetter(c)) {
                key.append(keyword.charAt(keywordIndex % keyword.length()));
                keywordIndex++;
            } else {
                key.append(c);
            }
        }
        return key.toString();
    }

    static String encrypt(String text, String key) {
        StringBuilder cipherText = new StringBuilder();

        for (int i = 0; i < text.length(); i++) {
            char tChar = text.charAt(i);
            char kChar = key.charAt(i);

            if (Character.isLetter(tChar)) {
                int base = 'A';
                int tIndex = Character.toUpperCase(tChar) - base;
                int kIndex = Character.toUpperCase(kChar) - base;

                int cipherIndex = (tIndex + kIndex) % 26;
                cipherText.append((char) (cipherIndex + base));
            } else {
                cipherText.append(tChar);
            }
        }
        return cipherText.toString();
    }

    static String decrypt(String cipherText, String key) {
        StringBuilder originalText = new StringBuilder();

        for (int i = 0; i < cipherText.length(); i++) {
            char cChar = cipherText.charAt(i);
            char kChar = key.charAt(i);

            if (Character.isLetter(cChar)) {
                int base = 'A';
                int cIndex = Character.toUpperCase(cChar) - base;
                int kIndex = Character.toUpperCase(kChar) - base;

                int origIndex = (cIndex - kIndex + 26) % 26;
                originalText.append((char) (origIndex + base));
            } else {
                originalText.append(cChar);
            }
        }
        return originalText.toString();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("====== Vigenere Cipher with Cryptanalysis ======");
        System.out.print("Enter text (plaintext for encryption OR ciphertext for cryptanalysis): ");
        String text = sc.nextLine().toUpperCase();

        System.out.println("\nChoose Mode:");
        System.out.println("1. Encrypt");
        System.out.println("2. Decrypt (Key known)");
        System.out.println("3. Cryptanalysis / Break Cipher (Key unknown)");

        int choice = sc.nextInt();
        sc.nextLine();

        switch(choice) {

        case 1: // Encryption
            System.out.print("Enter key: ");
            String keyE = sc.nextLine().toUpperCase();
            String genKeyE = generateKey(text, keyE);
            String encrypted = encrypt(text, genKeyE);
            System.out.println("\nEncrypted Text: " + encrypted);
            break;

        case 2: // Decryption
            System.out.print("Enter key: ");
            String keyD = sc.nextLine().toUpperCase();
            String genKeyD = generateKey(text, keyD);
            String decrypted = decrypt(text, genKeyD);
            System.out.println("\nDecrypted Text: " + decrypted);
            break;

        case 3: // Cryptanalysis (Manual assist mode)
            System.out.println("\n*** CRYPTANALYSIS MODE ***");
            System.out.print("Enter your guessed key: ");
            String guessedKey = sc.nextLine().toUpperCase();
            String genKeyG = generateKey(text, guessedKey);
            String guessedPlain = decrypt(text, genKeyG);
            System.out.println("\nAttempted Decryption: " + guessedPlain);
            System.out.println("(Try different key guesses!)");
            break;

        default:
            System.out.println("Invalid choice.");
        }

        sc.close();
    }
}
