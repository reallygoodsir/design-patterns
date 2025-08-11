package patterns.gof.creational.prototype;

import java.util.Date;

public class Person implements Cloneable {
    private String name;
    private Date birth;
    private int age;

    public Person(String name, Date birth, int age) {
        this.name = name;
        this.birth = birth;
        this.age = age;
    }

    public Person clone() {
        return new Person(name, birth, age);
    }
}
