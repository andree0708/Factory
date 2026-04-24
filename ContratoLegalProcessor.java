class ContratoLegalProcessor implements DocumentProcessor {
    @Override
    public ProcessingResult process(DocumentInfo doc) {
        String id = "CONT-" + doc.country.name().substring(0, 2) + "-" + System.currentTimeMillis();
        switch (doc.country) {
            case COLOMBIA:
                return new ProcessingResult(true, "Contrato revisado según normativa colombiana. " + doc.fileName, id, doc.fileName);
            case MEXICO:
                return new ProcessingResult(true, "Contrato revisado según normativa mexicana. " + doc.fileName, id, doc.fileName);
            case ARGENTINA:
                return new ProcessingResult(true, "Contrato revisado según normativa argentina. " + doc.fileName, id, doc.fileName);
            case CHILE:
                return new ProcessingResult(true, "Contrato revisado según normativa chilena. " + doc.fileName, id, doc.fileName);
            default:
                return new ProcessingResult(false, "País no soportado para contrato.", id, doc.fileName);
        }
    }
}