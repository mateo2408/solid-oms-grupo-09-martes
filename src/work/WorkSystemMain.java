package work;

public class WorkSystemMain {
    public static void main(String[] args) {
        WorkManager workManager = new WorkManager();
        MealManager mealManager = new MealManager();
        HumanWorker human = new HumanWorker();
        RobotWorker robot = new RobotWorker();

        workManager.assignWork(human);
        mealManager.provideMeal(human);
        workManager.assignWork(robot);
    }
}
