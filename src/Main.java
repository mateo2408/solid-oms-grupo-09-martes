public class Main {

    public static void main(String[] args) {

        HumanWorker human = new HumanWorker();
        RobotWorker robot = new RobotWorker();

        WorkManager workManager = new WorkManager();
        MealManager mealManager = new MealManager();

        workManager.assignWork(human);
        mealManager.provideMeal(human);

        workManager.assignWork(robot);
    }
}