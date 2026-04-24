class ContratoProcessorCreator extends DocumentProcessorCreator {
    @Override
    public DocumentProcessor createProcessor() {
        return new ContratoLegalProcessor();
    }
}