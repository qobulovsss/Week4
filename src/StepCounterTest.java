
public class StepCounterTest {
    public static void main(String[] args) {

        StepCounter userA = new StepCounter();
        StepCounter userB = new StepCounter();

        userA.walk(3000);
        System.out.println("User A: " + userA.getIndividualSteps());
        System.out.println("User B: " + userB.getIndividualSteps());
        System.out.println("Global total: " + StepCounter.getTotalStepsAllUsers());
        System.out.println();

        userB.walk(5000);
        System.out.println("User A: " + userA.getIndividualSteps());
        System.out.println("User B: " + userB.getTotalStepsAllUsers());
        System.out.println("User B: " + userB.getIndividualSteps());
        System.out.println("Global total: " + StepCounter.getTotalStepsAllUsers());
        System.out.println();

        StepCounter.resetGlobalSteps();
        System.out.println("After reset:");
        System.out.println("User A: " + userA.getIndividualSteps());
        System.out.println("User B: " + userB.getIndividualSteps());
        System.out.println("Global total: " + StepCounter.getTotalStepsAllUsers());
    }
}
