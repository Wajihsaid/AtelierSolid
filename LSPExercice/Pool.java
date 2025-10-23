package LSPExercice;

public class Pool {

    public void run() {
        Duck donaldDuck = new Duck();
        ElectronicDuck electricDuck = new ElectronicDuck();
        electricDuck.turnOn(); // Allume le canard électronique avant d'appeler les actions

        quack(donaldDuck, electricDuck);
        swim(donaldDuck, electricDuck);
    }

    private void quack(Quackable... ducks) {
        for (Quackable duck : ducks) {
            duck.quack();
        }
    }

    private void swim(Swimmable... ducks) {
        for (Swimmable duck : ducks) {
            duck.swim();
        }
    }

    public static void main(String[] args) {
        Pool pool = new Pool();
        pool.run();
    }
}
