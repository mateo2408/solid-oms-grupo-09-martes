package birds;

class Eagle extends Bird implements FlyingBird {

    @Override
    public void display() {
        System.out.println("This is an eagle.");
    }

    @Override
    public void fly() {
        System.out.println("Eagle is flying.");
    }
}