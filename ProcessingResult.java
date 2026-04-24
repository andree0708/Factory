class ProcessingResult {
    final boolean success;
    final String message;
    final String documentId;
    final String fileName;

    ProcessingResult(boolean success, String message, String documentId, String fileName) {
        this.success = success;
        this.message = message;
        this.documentId = documentId;
        this.fileName = fileName;
    }
}