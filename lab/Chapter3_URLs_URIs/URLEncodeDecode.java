import java.net.URLEncoder;
import java.net.URLDecoder;

public class URLEncodeDecode {
    public static void main(String[] args) throws Exception {
        String encoded = URLEncoder.encode("Hello World! I am doing 16@$%*\\ great", "UTF-8");
        System.out.println("Encoded: " + encoded);
        System.out.println("Decoded: " + URLDecoder.decode(encoded, "UTF-8"));
    }
}
