package level20.pattern.command;

public class LightOnCommand  implements Command{
    @Override
    public void execute() {
        System.out.println("Light ON");
    }
}
