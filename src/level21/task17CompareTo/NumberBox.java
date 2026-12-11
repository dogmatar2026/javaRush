package level21.task17;

public class NumberBox implements Comparable<NumberBox>{
    private int value;

    public NumberBox(int value) {
        this.value = value;
    }

    public int compareTo(NumberBox boxB) {
        return Integer.compare(this.value, boxB.value);
    }


}
