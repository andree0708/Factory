class ReporteFinancieroProcessorCreator extends DocumentProcessorCreator {
    @Override
    public DocumentProcessor createProcessor() {
        return new ReporteFinancieroProcessor();
    }
}