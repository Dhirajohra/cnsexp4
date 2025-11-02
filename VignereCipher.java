import java.util.Scanner; 

class VigenereCipher {
	static String generateKey(String text, String keyword) {
		StringBuilder key = new StringBuilder(); int keywordIndex = 0;

		for (int i = 0; i < text.length(); i++) { 
			char c = text.charAt(i);
			if (Character.isLetter(c)) { key.append(keyword.charAt(keywordIndex % keyword.length())); keywordIndex++;
			} else {
				key.append(c); 
			}
		}
	return key.toString();
}

static String encrypt(String text, String key) { StringBuilder cipherText = new StringBuilder();

	for (int i = 0; i < text.length(); i++) { char tChar = text.charAt(i);
		char kChar = key.charAt(i);

		if (Character.isLetter(tChar)) { int base = 'A';
			int tIndex = Character.toUpperCase(tChar) - base; int kIndex = Character.toUpperCase(kChar) - base;

			int cipherIndex = (tIndex + kIndex) % 26; cipherText.append((char) (cipherIndex + base));
		} else {
			cipherText.append(tChar);
		}
	}
	return cipherText.toString();
}

// Decrypt text
static String decrypt(String cipherText, String key) { StringBuilder originalText = new StringBuilder();

	for (int i = 0; i < cipherText.length(); i++) { char cChar = cipherText.charAt(i);
		char kChar = key.charAt(i);
		 
		if (Character.isLetter(cChar)) { int base = 'A';
			int cIndex = Character.toUpperCase(cChar) - base; int kIndex = Character.toUpperCase(kChar) - base;

			int origIndex = (cIndex - kIndex + 26) % 26; originalText.append((char) (origIndex + base));
		} else {
			originalText.append(cChar);
		}
	}
	return originalText.toString();
}

	public static void main(String[] args) { Scanner sc = new Scanner(System.in);

// User Input
		System.out.print("Enter the text to encrypt: "); String inputText = sc.nextLine().toUpperCase();

		System.out.print("Enter the keyword: "); String keyword = sc.nextLine().toUpperCase();

		// Key generation
		String key = generateKey(inputText, keyword);

		// Encryption
		String encrypted = encrypt(inputText, key); System.out.println("\nEncrypted Text: " + encrypted);

		// Decryption
		String decrypted = decrypt(encrypted, key); System.out.println("Decrypted Text: " + decrypted);
	}
}
