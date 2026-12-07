package birds;

class Sparrow extends Bird implements FlyingBird {

    @Override
    public void display() {
        System.out.println("This is a sparrow.");
    }

    @Override
    public void fly() {
        System.out.println("Sparrow is flying.");
    }
}