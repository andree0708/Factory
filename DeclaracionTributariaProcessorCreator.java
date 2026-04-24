class DeclaracionTributariaProcessorCreator extends DocumentProcessorCreator {
    @Override
    public DocumentProcessor createProcessor() {
        return new DeclaracionTributariaProcessor();
    }
}