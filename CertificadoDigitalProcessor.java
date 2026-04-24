class CertificadoDigitalProcessor implements DocumentProcessor {
    @Override
    public ProcessingResult process(DocumentInfo doc) {
        String id = "CERT-" + doc.country.name().substring(0, 2) + "-" + System.currentTimeMillis();
        switch (doc.country) {
            case COLOMBIA:
                return new ProcessingResult(true, "Certificado digital validado (Colombia - entidad certificadora). " + doc.fileName, id, doc.fileName);
            case MEXICO:
                return new ProcessingResult(true, "Certificado digital validado (México - entidad certificadora). " + doc.fileName, id, doc.fileName);
            case ARGENTINA:
                return new ProcessingResult(true, "Certificado digital validado (Argentina - entidad certificadora). " + doc.fileName, id, doc.fileName);
            case CHILE:
                return new ProcessingResult(true, "Certificado digital validado (Chile - entidad certificadora). " + doc.fileName, id, doc.fileName);
            default:
                return new ProcessingResult(false, "País no soportado para certificado.", id, doc.fileName);
        }
    }
}