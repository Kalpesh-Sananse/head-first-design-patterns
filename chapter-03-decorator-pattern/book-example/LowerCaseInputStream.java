import java.io.ByteArrayInputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

public class LowerCaseInputStream extends FilterInputStream {
    public static void main(String[] args) throws IOException {
        byte[] text = "HELLO, JAVA!".getBytes(StandardCharsets.US_ASCII);
        try (InputStream input = new LowerCaseInputStream(new ByteArrayInputStream(text))) {
            int letter;
            while ((letter = input.read()) != -1) {
                System.out.print((char) letter);
            }
            System.out.println();
        }
    }

    public LowerCaseInputStream(InputStream input) {
        super(input);
    }

    @Override
    public int read() throws IOException {
        return lowerAscii(in.read());
    }

    @Override
    public int read(byte[] buffer, int offset, int length) throws IOException {
        int count = in.read(buffer, offset, length);
        for (int i = 0; i < count; i++) {
            buffer[offset + i] = (byte) lowerAscii(buffer[offset + i] & 0xFF);
        }
        return count;
    }

    private static int lowerAscii(int letter) {
        if (letter >= 'A' && letter <= 'Z') {
            return letter + ('a' - 'A');
        }
        return letter;
    }
}
