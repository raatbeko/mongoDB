package project.mongodb.utils;

public class DiffUtil {

    public static String simpleDiff(String oldText, String newText) {
        return "Changes:\n- Old: " + oldText + "\n- New: " + newText;
    }
}
