import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

class BatchProcessor {
    private final List<String> logLines = new ArrayList<>();
    private final List<String> errorLog = new ArrayList<>();

    List<String> getLogLines() { return new ArrayList<>(logLines); }
    List<String> getErrorLog() { return new ArrayList<>(errorLog); }

    void processBatch(List<DocumentInfo> documents) {
        logLines.clear();
        errorLog.clear();
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        logLines.add("=== Inicio de lote: " + timestamp + " | Total documentos: " + documents.size() + " ===");

        int processed = 0;
        int failed = 0;

        for (int i = 0; i < documents.size(); i++) {
            DocumentInfo doc = documents.get(i);
            int num = i + 1;
            try {
                DocumentProcessorCreator creator = CreatorFactory.getCreator(doc.type);
                DocumentProcessor processor = creator.createProcessor();
                ProcessingResult result = processor.process(doc);

                if (result.success) {
                    logLines.add("[" + num + "] OK - " + result.fileName + " | " + result.message);
                    processed++;
                } else {
                    logLines.add("[" + num + "] ERROR - " + result.fileName + " | " + result.message);
                    errorLog.add("Doc " + num + " (" + result.fileName + "): " + result.message);
                    failed++;
                }
            } catch (Exception e) {
                String errMsg = "Error procesando documento " + num + " (" + doc.fileName + "): " + e.getMessage();
                logLines.add("[" + num + "] FALLO - " + doc.fileName + " | " + e.getMessage());
                errorLog.add(errMsg);
                failed++;
            }
        }

        logLines.add("=== Fin de lote: procesados OK=" + processed + ", fallidos=" + failed + " ===");
    }
}