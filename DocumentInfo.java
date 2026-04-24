import java.io.File;

class DocumentInfo {
    final String filePath;
    final String format;   
    final DocumentType type;
    final Country country;
    final String fileName;

    DocumentInfo(String filePath, String format, DocumentType type, Country country) {
        this.filePath = filePath;
        this.fileName = new File(filePath).getName();
        this.format = format == null || format.isEmpty() ? "txt" : format.toLowerCase();
        this.type = type;
        this.country = country;
    }
}