public class main {
    public static void main(String[] args) {
        HRSLogic HRS = new HRSLogic("abcdeca");
        System.out.println(HRS);
        HRS.enactTableFillingLogic();
        System.out.println(HRS);
        System.out.println(HRS.enactSequenceRecoveryLogic());
    }
}
