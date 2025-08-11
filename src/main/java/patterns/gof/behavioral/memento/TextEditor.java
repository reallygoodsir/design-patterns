package patterns.gof.behavioral.memento;

public class TextEditor {
    private String text;

    public void write(String newText) {
        this.text = newText;
    }

    public String getText() {
        return text;
    }

    public Memento save() {
        return new Memento(text);
    }

    public void restore(Memento memento) {
        this.text = memento.getSavedText();
    }

    // Memento inner class
    public static class Memento {
        private final String savedText;

        public Memento(String text) {
            this.savedText = text;
        }

        private String getSavedText() {
            return savedText;
        }
    }
}

