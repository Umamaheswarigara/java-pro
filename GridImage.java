package project;
import java.io.File;
import java.nio.file.Paths;


public class GridImage {
	public static void main(String[] args) throws Exception {
        String imagePath = "input.jpg"; // your path
        System.out.println("Working dir: " + System.getProperty("user.dir"));
        System.out.println("Resolved path: " + Paths.get(imagePath).toAbsolutePath());
        File f = new File(imagePath);
        System.out.println("Exists: " + f.exists());
        System.out.println("Is file: " + f.isFile());
        System.out.println("Can read: " + f.canRead());
        if (!f.exists()) {
            System.err.println("File not found. Use an absolute path or put the file in the working directory.");
            return;
        }
        // ... then your ImageIO.read(...) code
    }

}
