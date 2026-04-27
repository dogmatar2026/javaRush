package level20.functionalInterface.task16;
@FunctionalInterface
public interface StringTransformer {
    public abstract String transformer(String s);

    default void printTransformed(String s){
        System.out.println(transformer(s));
    }
}
