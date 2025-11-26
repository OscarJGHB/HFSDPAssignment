import java.util.ArrayList;
import java.util.Arrays;

public class DPTable {

    private ArrayList<ArrayList<TableElement>> table;


    public DPTable(int i, int j){
        table = new ArrayList<>();
        for (int k=0;k<i;k++){
            table.add(new ArrayList<>());
            for (int l=0;l<j;l++){
                table.get(k).add(TableElement.makeBaseCaseElem(0,k,l));
            }
        }
    }

    public void fillSpot(int i, int j, TableElement element){
        table.get(i).set(j,element);
    }

    public void fillSpot(TableElement element){
        int i = element.getThisCoord().i();
        int j = element.getThisCoord().j();
        fillSpot(i,j,element);
    }

    public TableElement get(int i, int j){
        return table.get(i).get(j);
    }

    @Override
    public String toString() {
        String tableString = "";
        for (ArrayList<TableElement> list : table){
            tableString += list.toString() + "\n";
        }
        return tableString;
    }
}
