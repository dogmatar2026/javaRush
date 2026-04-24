package level20.task06;

public class Student extends Person implements Identifiable {

    public Student(String name) {
        super(name);
    }

    public void printInfo(){
        System.out.println(name + " " + ID);
    };
}
