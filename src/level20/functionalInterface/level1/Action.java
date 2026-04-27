package level20.functionalInterface.level1;
@FunctionalInterface
public interface Action {
    void act(String s);
    default void print(){
        System.out.println("Hello from MyInterface");
    }
}
