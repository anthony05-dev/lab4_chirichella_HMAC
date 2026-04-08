import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.util.HexFormat;

public class HMACUtil {

    private static final String ALGORITHM = "HmacSHA256";

    public static String generateHMAC(String message, String secretKey) throws Exception {
        Mac mac = Mac.getInstance(ALGORITHM);
        SecretKeySpec keySpec = new SecretKeySpec(secretKey.getBytes("UTF-8"), ALGORITHM);
        mac.init(keySpec);
        byte[] rawHmac = mac.doFinal(message.getBytes("UTF-8"));
        return HexFormat.of().formatHex(rawHmac);
    }

    public static boolean verifyHMAC(String message, String secretKey, String receivedHmac) throws Exception {
        String computedHmac = generateHMAC(message, secretKey);
        return computedHmac.equalsIgnoreCase(receivedHmac);
    }
}