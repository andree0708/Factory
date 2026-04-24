class CreatorFactory {
    static DocumentProcessorCreator getCreator(DocumentType type) {
        switch (type) {
            case FACTURA_ELECTRONICA: return new FacturaProcessorCreator();
            case CONTRATO_LEGAL: return new ContratoProcessorCreator();
            case REPORTE_FINANCIERO: return new ReporteFinancieroProcessorCreator();
            case CERTIFICADO_DIGITAL: return new CertificadoDigitalProcessorCreator();
            case DECLARACION_TRIBUTARIA: return new DeclaracionTributariaProcessorCreator();
            default: return new FacturaProcessorCreator();
        }
    }
}