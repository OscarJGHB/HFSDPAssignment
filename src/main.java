public class main {
    public static void main(String[] args) {
        testHFS("abcdeca","acdca");
        testHFS("abba","abba");
        testHFS("abcde","a");
        testHFS("accdcb","ccc");
        testHFS("alligator","alla");
        testHFS("College Of Charleston","olegelo");
    }


    public static void testHFS(String originalString, String expectedReflection){
        HRSLogic HRS = new HRSLogic(originalString);
        HRS.fillTable();
        String result = HRS.recoverSequence();
        int tableSize = originalString.length();
        System.out.printf("%dx%d Lookup Table:\n%s\n", tableSize, tableSize, HRS.toString());
        System.out.printf("Result:\n" +
                "\tExpected : %-10s of length %d\n" +
                "\tReceived : %-10s of length %d\n" +
                "\tVerdict  : %-10s\n\n", expectedReflection,expectedReflection.length(),result,result.length(),expectedReflection.equals(result) ? "Correct" : "Incorrect");
    }
}
