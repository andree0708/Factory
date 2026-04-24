class FacturaElectronicaProcessor implements DocumentProcessor {
    @Override
    public ProcessingResult process(DocumentInfo doc) {
        String id = "FACT-" + doc.country.name().substring(0, 2) + "-" + System.currentTimeMillis();
        switch (doc.country) {
            case COLOMBIA:
                return new ProcessingResult(true, "Factura validada según DIAN (Colombia). " + doc.fileName, id, doc.fileName);
            case MEXICO:
                return new ProcessingResult(true, "Factura validada según SAT (México). " + doc.fileName, id, doc.fileName);
            case ARGENTINA:
                return new ProcessingResult(true, "Factura validada según AFIP (Argentina). " + doc.fileName, id, doc.fileName);
            case CHILE:
                return new ProcessingResult(true, "Factura validada según SII (Chile). " + doc.fileName, id, doc.fileName);
            default:
                return new ProcessingResult(false, "País no soportado para factura.", id, doc.fileName);
        }
    }
}