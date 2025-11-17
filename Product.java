import java.io.IOException;
import java.io.RandomAccessFile;

public class Product {

    public static final int NAME_LEN = 35;
    public static final int DESC_LEN = 75;
    public static final int ID_LEN = 6;

    public static final int NAME_BYTES = NAME_LEN * 2;
    public static final int DESC_BYTES = DESC_LEN * 2;
    public static final int ID_BYTES = ID_LEN * 2;
    public static final int COST_BYTES = 8;

    public static final int RECORD_SIZE = NAME_BYTES + DESC_BYTES + ID_BYTES + COST_BYTES;

    private String name;
    private String description;
    private String id;
    private double cost;

    public Product(String name, String description, String id, double cost) {
        this.name = pad(name, NAME_LEN);
        this.description = pad(description, DESC_LEN);
        this.id = pad(id, ID_LEN);
        this.cost = cost;
    }

    public Product() {
    }

    private String pad(String text, int length) {
        StringBuilder sb = new StringBuilder(text);
        while (sb.length() < length) {
            sb.append(" ");
        }
        return sb.substring(0, length);
    }

    private String readFixedString(RandomAccessFile file, int length) throws IOException {
        char[] chars = new char[length];
        for (int i = 0; i < length; i++) {
            chars[i] = file.readChar();
        }
        return new String(chars).trim();
    }

    public void write(RandomAccessFile file) throws IOException {
        writeFixed(file, name);
        writeFixed(file, description);
        writeFixed(file, id);
        file.writeDouble(cost);
    }

    public void read(RandomAccessFile file) throws IOException {
        this.name = readFixedString(file, NAME_LEN);
        this.description = readFixedString(file, DESC_LEN);
        this.id = readFixedString(file, ID_LEN);
        this.cost = file.readDouble();
    }

    private void writeFixed(RandomAccessFile file, String text) throws IOException {
        for (int i = 0; i < text.length(); i++) {
            file.writeChar(text.charAt(i));
        }
    }

    public String getName() {
        return name.trim();
    }

    public String toString() {
        return getName() + " | " + description.trim() + " | " + id.trim() + " | $" + cost;
    }
}
