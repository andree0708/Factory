class DeclaracionTributariaProcessor implements DocumentProcessor {
    @Override
    public ProcessingResult process(DocumentInfo doc) {
        String id = "DECL-" + doc.country.name().substring(0, 2) + "-" + System.currentTimeMillis();
        switch (doc.country) {
            case COLOMBIA:
                return new ProcessingResult(true, "Declaración tributaria validada (Colombia - DIAN). " + doc.fileName, id, doc.fileName);
            case MEXICO:
                return new ProcessingResult(true, "Declaración tributaria validada (México - SAT). " + doc.fileName, id, doc.fileName);
            case ARGENTINA:
                return new ProcessingResult(true, "Declaración tributaria validada (Argentina - AFIP). " + doc.fileName, id, doc.fileName);
            case CHILE:
                return new ProcessingResult(true, "Declaración tributaria validada (Chile - SII). " + doc.fileName, id, doc.fileName);
            default:
                return new ProcessingResult(false, "País no soportado para declaración.", id, doc.fileName);
        }
    }
}