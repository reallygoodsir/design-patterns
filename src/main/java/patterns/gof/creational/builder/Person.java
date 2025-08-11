package patterns.gof.creational.builder;

// Product class
class Person {
    private String name;
    private String address;
    private String phone;

    private Person(PersonBuilder builder) {
        this.name = builder.name;
        this.address = builder.address;
        this.phone = builder.phone;
    }

    public void showInfo() {
        System.out.println(name);
        System.out.println(address);
        System.out.println(phone);
    }

    public static class PersonBuilder {
        private String name;
        private String address;
        private String phone;

        public PersonBuilder(String name) {
            this.name = name;
        }

        public PersonBuilder address(String address) {
            this.address = address;
            return this;
        }

        public PersonBuilder phone(String phone) {
            this.phone = phone;
            return this;
        }

        public Person build() {
            return new Person(this);
        }
    }


//    // private constructor
//    private Person(PersonBuilder builder) {
//        this.name = builder.name;
//        this.address = builder.address;
//        this.phone = builder.phone;
//    }
//
//    public void showInfo() {
//        System.out.println("Name: " + name);
//        System.out.println("Address: " + address);
//        System.out.println("Phone: " + phone);
//    }
//
//    // Builder
//    public static class PersonBuilder {
//        private String name;
//        private String address;
//        private String phone;
//
//        public PersonBuilder(String name) {
//            this.name = name; // required
//        }
//
//        public PersonBuilder setAddress(String address) {
//            this.address = address;
//            return this;
//        }
//
//        public PersonBuilder setPhone(String phone) {
//            this.phone = phone;
//            return this;
//        }
//
//        public Person build() {
//            return new Person(this);
//        }
//    }
}
