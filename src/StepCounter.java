
public class StepCounter {
    private static int totalStepsAllUsers = 0;
    private int individualSteps;
    public StepCounter() {
        this.individualSteps = 0;
    }
    public void walk(int steps) {
        if (steps > 0) {
            this.individualSteps += steps;
            totalStepsAllUsers += steps;
            System.out.println("Added " + steps + " steps");
        } else {
            System.out.println("Steps must be positive. No steps added.");
        }
    }
    public int getIndividualSteps() {
        return individualSteps;
    }
    public static int getTotalStepsAllUsers() {
        return totalStepsAllUsers;
    }
    public static void resetGlobalSteps() {
        totalStepsAllUsers = 0;
        System.out.println("Global step counter has been reset to 0");
    }
    public void displayUserInfo(String userName) {
        System.out.println(userName + " - Individual steps: " + individualSteps);
    }
}
