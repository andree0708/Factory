class CertificadoDigitalProcessorCreator extends DocumentProcessorCreator {
    @Override
    public DocumentProcessor createProcessor() {
        return new CertificadoDigitalProcessor();
    }
}