import java.io.IOException;

class FileProcessor {
    void process(String filename) throws IOException {
        System.out.println("Processing file: " + filename);
    }

    void process(String filename, String mode) throws IOException {
        System.out.println("Processing " + filename + " in " + mode + " mode");
    }
}

class TextProcessor extends FileProcessor {
    @Override
    void process(String filename) {
        try {
            if (!filename.endsWith(".txt")) {
                throw new IOException("TextProcessor accepts .txt files only.");
            }
            System.out.println("Text file processed: " + filename);
        } catch (IOException e) {
            System.out.println("Text processing error: " + e.getMessage());
        }
    }

    @Override
    void process(String filename, String mode) {
        System.out.println("Text file " + filename + " processed using " + mode);
    }
}

class ImageProcessor extends FileProcessor {
    @Override
    void process(String filename) throws IOException {
        if (!filename.endsWith(".jpg") && !filename.endsWith(".png")) {
            throw new IOException("Unsupported image file.");
        }
        System.out.println("Image processed: " + filename);
    }

    // This overload handles the exception internally.
    void process(String filename, String mode) {
        System.out.println("Image " + filename + " processed in " + mode + " mode");
    }
}

public class ExceptionHandlingOverriddenMethod {
    public static void main(String[] args) {
        FileProcessor text = new TextProcessor();
        FileProcessor image = new ImageProcessor();

        try {
            text.process("notes.txt");
            text.process("photo.jpg");
            image.process("picture.png");
            image.process("document.pdf");
        } catch (IOException e) {
            System.out.println("Caught IOException: " + e.getMessage());
        }

        try {
            text.process("notes.txt", "READ");
            image.process("picture.png", "RESIZE");
        } catch (IOException e) {
            System.out.println("Caught IOException: " + e.getMessage());
        }
    }
}

// An overriding method may declare fewer/narrower checked exceptions,
// but not a broader checked exception than the superclass method.
