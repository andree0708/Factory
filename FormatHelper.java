import java.util.*;

class FormatHelper {
    private static final Set<String> ALLOWED = new HashSet<>(Arrays.asList("pdf", "doc", "docx", "md", "csv", "txt", "xlsx"));

    static String getFormatFromPath(String path) {
        if (path == null) return "txt";
        int i = path.lastIndexOf('.');
        if (i < 0 || i >= path.length() - 1) return "txt";
        String ext = path.substring(i + 1).toLowerCase();
        return ALLOWED.contains(ext) ? ext : "txt";
    }

    static boolean isAllowedFormat(String path) {
        return ALLOWED.contains(getFormatFromPath(path));
    }
}