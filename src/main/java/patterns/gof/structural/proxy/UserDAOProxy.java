package patterns.gof.structural.proxy;

public class UserDAOProxy {
    private UserDAO dao;

    public UserDAOProxy(UserDAO dao) {
        this.dao = dao;
    }


    public void save(String id, String name) {

        // check if id exists in DB
        // start transaction
        dao.save(id, name);
        // commit transaction
    }
}
