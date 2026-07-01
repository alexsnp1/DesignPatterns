package Adapter.first;

public class Main {
    public static void main(String[] args) {
        DocumentProcessor processor = new DocProcessor();
        processor.process();
        DocumentProcessor adapter = new PdfToDocAdapter(new PdfProcessor());
        adapter.process();
    }
}
