import javafx.scene.control.Tab;

public class TableElement {
    public record Coordinate(int i, int j) {}

    private final int value;
    private final Coordinate thisCoord;
    private final boolean isBaseCase;
    private final TableElement pointsTo;

    private TableElement(int value, int i, int j, boolean isBaseCase, TableElement pointsTo) {
        this.value = value;
        this.thisCoord = new Coordinate(i, j);
        this.isBaseCase = isBaseCase;
        this.pointsTo = pointsTo;
    }

    public static TableElement makeBaseCaseElem(int value, int i, int j){
        return new TableElement(value, i, j, true, null);
    }

    public static TableElement makeRegularElem(int value, int i, int j, TableElement pointsTo){
        return new TableElement(value, i, j, false, pointsTo);
    }

    public int  getValue() {
        return value;
    }
    public Coordinate getThisCoord() {
        return thisCoord;
    }
    public boolean isBaseCase() {
        return isBaseCase;
    }
    public TableElement getPointsTo() {
        return pointsTo;
    }


    public String toString(){
        return String.valueOf(this.value);
    }
}
