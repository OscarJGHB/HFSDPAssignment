import java.util.ArrayList;
import java.util.Arrays;

public class main {
    public static void main(String[] args) {

        //in some tests when max(val1,val2) where val1 = val2, val1 will always be selected
        ArrayList<String> stringToTest = new ArrayList<>(Arrays.asList("testing","advanced algorithms","abcdeca","abba","abcde","accdcb","alligator","College Of Charleston"));
        ArrayList<String> resultString = new ArrayList<>(Arrays.asList("tet","advda","acdca","abba","a","ccc","alla","olegelo"));
        if(stringToTest.size() != resultString.size()) {
            System.out.printf("Length Mismatch in String (%d) and Result Lists (%d)", stringToTest.size(),resultString.size());
            System.exit(1);
        }

        int passes = 0;
        for(int i = 0; i < stringToTest.size(); i++) {
            if (testHFS(true,stringToTest.get(i),resultString.get(i))){
                passes++;
            }
        }
        System.out.printf("%d/%d tests passed", passes, stringToTest.size());
    }


    public static boolean testHFS(boolean printResults,String originalString, String expectedReflection){
        HRSLogic HRS = new HRSLogic(originalString);
        HRS.fillTable();
        String result = HRS.recoverSequence();
        int tableSize = originalString.length();
        boolean passOrFail = expectedReflection.equals(result);
        if(printResults){
            System.out.printf("%dx%d Lookup Table:\n%s\n", tableSize, tableSize, HRS.toString());
            System.out.printf("Result:\n" +
                    "\tExpected : %-10s of length %d\n" +
                    "\tReceived : %-10s of length %d\n" +
                    "\tVerdict  : %-10s\n\n", expectedReflection,expectedReflection.length(),result,result.length(),passOrFail ? "Correct" : "Incorrect");
        }
        return passOrFail;
    }
}
