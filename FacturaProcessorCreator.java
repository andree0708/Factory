class FacturaProcessorCreator extends DocumentProcessorCreator {
    @Override
    public DocumentProcessor createProcessor() {
        return new FacturaElectronicaProcessor();
    }
}