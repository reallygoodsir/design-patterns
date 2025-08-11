package patterns.gof.behavioral.memento;

public class History {
    private TextEditor.Memento savedState;

    public void save(TextEditor.Memento memento) {
        this.savedState = memento;
    }

    public TextEditor.Memento restore() {
        return savedState;
    }
}
