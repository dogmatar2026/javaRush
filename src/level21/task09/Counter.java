package level21.task09;

public interface Counter {
    public void increment();
    public default void reset(){
        System.out.println("Counter reset");
    };
}
