package exercice1;

import java.io.File;

public class FileUtils {
	public static boolean exists(String path) {
		File f = new File(path);
		return f.exists();
	}

	public static boolean delete(String path) {
		File f = new File(path);
		return f.delete();
	}

}

