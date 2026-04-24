package level20.task10;

public class User implements Nameable, java.io.Serializable {
    public String name;
    @Override
    public String getName() {
        return name;
    }

    public User(String name) {
        this.name = name;
    }
}
