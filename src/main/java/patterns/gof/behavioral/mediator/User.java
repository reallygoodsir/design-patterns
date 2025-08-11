package patterns.gof.behavioral.mediator;

public class User {
    private String name;
    private ChatMediator chat;

    public User(String name, ChatMediator chat) {
        this.name = name;
        this.chat = chat;
    }

    public void send(String message) {
        System.out.println(name + " sends: " + message);
        chat.sendMessage(message, this);
    }

    public void receive(String message) {
        System.out.println(name + " received: " + message);
    }
}
