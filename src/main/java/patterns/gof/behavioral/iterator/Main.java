
package patterns.gof.behavioral.iterator;

public class Main {
    public static void main(String[] args) {
        NameCollection nameCollection = new NameCollection();
        MyIterator iterator = nameCollection.createIterator();

        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }
    }
}
