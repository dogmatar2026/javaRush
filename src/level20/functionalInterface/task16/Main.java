package level20.functionalInterface.task16;

public class Main {
    public static void main(String[] args) {
        StringTransformer transformer1 = new StringTransformer() {
            @Override
            public String transformer(String s) {
                return s.toLowerCase();
            }
        };

        transformer1.printTransformed("JAVA ROCKS1");



        StringTransformer transformer = s -> s.toLowerCase();

        transformer.printTransformed("JAVA ROCKS");
    }
}
