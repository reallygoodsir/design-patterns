package patterns.gof.behavioral.memento;

public class Main {
    public static void main(String[] args) {
        TextEditor editor = new TextEditor();
        History history = new History();

        editor.write("Hello world!");
        System.out.println("Current text: " + editor.getText());

        history.save(editor.save());  // Save state

        editor.write("New text here...");
        System.out.println("Changed text: " + editor.getText());

        editor.restore(history.restore());  // Undo
        System.out.println("Restored text: " + editor.getText());
    }
}

