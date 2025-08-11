package patterns.gof.behavioral.iterator;

public class NameCollection implements MyCollection {
    private String[] names = {"Alice", "Bob", "Charlie"};

    public MyIterator createIterator() {
        return new NameIterator();
    }

    private class NameIterator implements MyIterator {
        private int index = 0;

        public boolean hasNext() {
            return index < names.length;
        }

        public String next() {
            return names[index++];
        }
    }
}
