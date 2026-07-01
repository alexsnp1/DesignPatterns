package Adapter.first;

public class PdfToDocAdapter implements DocumentProcessor {
    private PdfProcessor pdfProcessor = new PdfProcessor();

    public PdfToDocAdapter(PdfProcessor pdfProcessor) {
        this.pdfProcessor = pdfProcessor;
    }

    @Override
    public void process() {
        pdfProcessor.processPdf();
    }
}
