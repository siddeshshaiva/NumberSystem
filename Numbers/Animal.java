package Numbers;

class Animal {
    Animal(String type) {
        System.out.println("Animal type: ");
    }
}

class Dog extends Animal {
    Dog() {
        super("Dog");  // Calls parent constructor with "Dog"
        System.out.println("Dog constructor called");
    }

    public static void main(String[] args) {
        Dog d = new Dog();  // Create a Dog object
    }
}


