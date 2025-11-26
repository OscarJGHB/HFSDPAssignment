import static java.lang.Math.max;


public class HRSLogic {
    private final String string;
    private final DPTable table;

    public HRSLogic(String string) {
        this.string = string;
        table = new DPTable(string.length(),string.length());
    }

    public void fillTable(){
        //table fill direction:
        //j=0, but increments every loop until j>=n (MAIN LOOP)
        //start at i=n-1 always that decrements until <0,

        for(int j=0;j<string.length();j++){
           for(int i=string.length()-1;i>=0;i--){
               //base case i>j
               if(i>j){
                   table.fillSpot(TableElement.makeBaseCaseElem(0,i,j));
               }

               //base case i=j
               else if(i==j){
                   table.fillSpot(TableElement.makeBaseCaseElem(1,i,j));
               }

               //non base case but not equal
               else if(string.charAt(i)!=string.charAt(j)){
                   //choose between left or bottom
                   TableElement leftVal = table.get(i,j-1);
                   TableElement bottomVal = table.get(i+1,j);
                   int maxVal = Math.max(leftVal.getValue(),bottomVal.getValue());
                   TableElement elem = maxVal == leftVal.getValue() ? leftVal : bottomVal;

                   table.fillSpot(TableElement.makeRegularElem(elem.getValue(),i,j,elem));
               }
               //non base case and do match
               else if(string.charAt(i)==string.charAt(j)){
                   TableElement diagonal = table.get(i+1,j-1);
                   table.fillSpot(TableElement.makeRegularElem(diagonal.getValue()+2,i,j,diagonal));
               }
           }
        }
    }
    public String getPrintableTable() {
        return table.toString();
    }

    public String recoverSequence(){
        return recoverSequence(0,string.length()-1); //this is if i and j correspond to the entire string
    }

    //if the goal is to perform this on a substring using the same table
    public String recoverSequence(int subStrLeft, int subStrRight){
        //start at i=0, j = n-1
        StringBuilder result = new StringBuilder();
        TableElement elem = table.get(subStrLeft,subStrRight);
        while(!elem.isBaseCase()){
            //if the pointer from elem is diagonal
            int i = elem.getThisCoord().i();
            int j = elem.getThisCoord().j();

            int k = elem.getPointsTo().getThisCoord().i();
            int l = elem.getPointsTo().getThisCoord().j();

            //if one of these is unchanged then we do not have diagonal arrow
            if(i != k && j != l){
                result.append(string.charAt(i));
            }
            elem = table.get(k,l); //follow arrow
        }

        //prime the other side
        String reflection = new StringBuilder(result.toString()).reverse().toString();

        //see which base case it was
        if(elem.getValue() == 1){
            result.append(string.charAt(elem.getThisCoord().i()));
        }
        return result.append(reflection).toString();
    }

    @Override
    public String toString() {
        String tableStr = table.toString();
        String[] tableStrArr = tableStr.split("\n");
        StringBuilder leftStrWArray = new StringBuilder();
        int strIndex = 0;
        for (String s : tableStrArr) {
            leftStrWArray.append(string.charAt(strIndex)).append(s).append("\n");
            strIndex++;
        }

        StringBuilder topString = new StringBuilder(" ");
        topString.append(String.join("  ", string.split("")));


        return String.format("String: \"%s\"\n %s\n%s", string, topString, leftStrWArray);
    }
}
