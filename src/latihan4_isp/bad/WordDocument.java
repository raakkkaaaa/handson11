package latihan4_isp.bad;

public class WordDocument implements Document {

    private String fileName;

    public WordDocument(String fileName) {
        this.fileName = fileName;
    }

    @Override
    public void read() {
        System.out.println("[WORD] Reading document: " + fileName);
    }

    @Override
    public void edit(String content) {
        System.out.println("[WORD] Editing document: " + fileName +
                " with content: " + content);
    }

    @Override
    public void print() {
        System.out.println("[WORD] Printing document: " + fileName);
    }

    @Override
    public void calculate(String formula) {
        throw new UnsupportedOperationException("Word documents cannot calculate");
    }

    @Override
    public void resize(int width, int height) {
        throw new UnsupportedOperationException("Word documents cannot be resized");
    }
}
