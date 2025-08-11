package patterns.gof.structural.proxy;

public class App {
    public static void main(String[] args) {
        UserDAO userDAO = new UserDAO();

        UserDAOProxy userDAOProxy = new UserDAOProxy(userDAO);

        userDAOProxy.save("1", "mike");
    }
}
