import java.security.*;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import java.util.Base64;

/** PBKDF2 password hashing; plaintext passwords are never stored. */
public final class PasswordUtil {
    private PasswordUtil() {}
    public static String newSalt() { byte[] b=new byte[16]; new SecureRandom().nextBytes(b); return Base64.getEncoder().encodeToString(b); }
    public static String hash(String password, String salt) {
        try {
            PBEKeySpec spec=new PBEKeySpec(password.toCharArray(), Base64.getDecoder().decode(salt), 120000, 256);
            byte[] out=SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(spec).getEncoded(); spec.clearPassword();
            return Base64.getEncoder().encodeToString(out);
        } catch (GeneralSecurityException e) { throw new IllegalStateException("Password hashing unavailable",e); }
    }
    public static boolean verify(String password, String salt, String expected) {
        return MessageDigest.isEqual(hash(password,salt).getBytes(java.nio.charset.StandardCharsets.UTF_8), expected.getBytes(java.nio.charset.StandardCharsets.UTF_8));
    }
}
