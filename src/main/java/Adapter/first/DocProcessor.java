package Adapter.first;

public class DocProcessor implements DocumentProcessor {
    @Override
    public void process() {
        System.out.println("Process DOC file");
    }
}
