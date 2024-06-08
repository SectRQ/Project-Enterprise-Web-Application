package app.security;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Base64;

public class SecureHasher {

    // Configure a password hasher
    private static MessageDigest saltedMessageDigest = getMessageDigest("SHA-512");
    private static String secretSalt = "HvA-HBO-3cD2eFgH1jK4mN6pQ8sT0vZ-ICT";
    private static MessageDigest getMessageDigest(String algorithm) {

        MessageDigest md;
        try {
            md = MessageDigest.getInstance(algorithm);
            // apply a secret salt to the hasher
            md.update(String.format("%-16s",secretSalt).getBytes(StandardCharsets.UTF_8));

            // reset the md before its first use
            md.reset();
            return md;
        } catch (Exception ex) {
            // try to fallback on SHA-256
            if (!algorithm.equals("SHA-256"))
                return getMessageDigest("SHA-256");
        }
        // nothing found
        return null;
    }

    public static String secureHash(String source) {
        if (saltedMessageDigest == null || source == null) return null;

        // hash the source using the salted SHA hasher
        byte[] hashedResult = saltedMessageDigest.digest(source.getBytes(StandardCharsets.UTF_8));

        // convert the hashed result to a string
        String result = Base64.getEncoder().encodeToString(hashedResult);
        return result;
    }
}
