import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.MultiFormatWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import java.nio.file.Path;
import java.util.EnumMap;
import java.util.Map;

public class QrCodeGenerator {
    public static void main(String[] args) throws Exception {
        String content = args.length > 0 ? args[0] : "https://example.com";
        Path outputPath = Path.of(args.length > 1 ? args[1] : "qrcode.png");

        int width = 300;
        int height = 300;
        Map<EncodeHintType, Object> hints = new EnumMap<>(EncodeHintType.class);
        hints.put(EncodeHintType.CHARACTER_SET, "UTF-8");

        BitMatrix matrix = new MultiFormatWriter()
                .encode(content, BarcodeFormat.QR_CODE, width, height, hints);

        MatrixToImageWriter.writeToPath(matrix, "PNG", outputPath);
        System.out.println("QR code saved to: " + outputPath.toAbsolutePath());
    }
}
