package DSA;

import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.List;

public class test {

//    ----------------> Hashing

//    public static void main(String[] args) throws Exception {
//        int no = 3423;
//        String hash = md5(String.valueOf(no));
//        System.out.println(hash);
//    }
//
//    public static String md5(String input) throws Exception {
//        MessageDigest md = MessageDigest.getInstance("MD5");
//        byte[] digest = md.digest(input.getBytes());
//
//        StringBuilder hex = new StringBuilder();
//        for (byte b : digest) {
//            hex.append(String.format("%02x", b));
//        }
//
//        return hex.toString();
//    }


//    ----------------> Ecrypt / Decrypt

    private static final String SECRET = "1234567890123456"; // 16 chars = 128-bit key

    public static void main(String[] args) throws Exception {
        String original = "12345";

        String encrypted = encrypt(original);
        String decrypted = decrypt(encrypted);

        System.out.println("Original  : " + original);
        System.out.println("Encrypted : " + encrypted);
        System.out.println("Decrypted : " + decrypted);
    }

    public static String encrypt(String data) throws Exception {
        SecretKeySpec key = new SecretKeySpec(SECRET.getBytes(), "AES");

        Cipher cipher = Cipher.getInstance("AES");
        cipher.init(Cipher.ENCRYPT_MODE, key);

        byte[] encryptedBytes = cipher.doFinal(data.getBytes());

        return Base64.getEncoder().encodeToString(encryptedBytes);
    }

    public static String decrypt(String encryptedData) throws Exception {
        SecretKeySpec key = new SecretKeySpec(SECRET.getBytes(), "AES");

        Cipher cipher = Cipher.getInstance("AES");
        cipher.init(Cipher.DECRYPT_MODE, key);

        byte[] decodedBytes = Base64.getDecoder().decode(encryptedData);

        byte[] decryptedBytes = cipher.doFinal(decodedBytes);

        return new String(decryptedBytes);
    }
}
