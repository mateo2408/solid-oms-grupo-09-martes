package birds;

public class BirdSystemMain {
    public static void main(String[] args) {
        Sparrow sparrow = new Sparrow();
        Penguin penguin = new Penguin();
        Eagle eagle = new Eagle();

        sparrow.display();
        penguin.display();
        eagle.display();

        sparrow.fly();
        eagle.fly();
    }
}
