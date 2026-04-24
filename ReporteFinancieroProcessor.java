class ReporteFinancieroProcessor implements DocumentProcessor {
    @Override
    public ProcessingResult process(DocumentInfo doc) {
        String id = "REP-" + doc.country.name().substring(0, 2) + "-" + System.currentTimeMillis();
        switch (doc.country) {
            case COLOMBIA:
                return new ProcessingResult(true, "Reporte financiero validado (Colombia - estándar local). " + doc.fileName, id, doc.fileName);
            case MEXICO:
                return new ProcessingResult(true, "Reporte financiero validado (México - estándar local). " + doc.fileName, id, doc.fileName);
            case ARGENTINA:
                return new ProcessingResult(true, "Reporte financiero validado (Argentina - estándar local). " + doc.fileName, id, doc.fileName);
            case CHILE:
                return new ProcessingResult(true, "Reporte financiero validado (Chile - estándar local). " + doc.fileName, id, doc.fileName);
            default:
                return new ProcessingResult(false, "País no soportado para reporte financiero.", id, doc.fileName);
        }
    }
}