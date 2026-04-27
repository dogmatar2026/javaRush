package level20.pattern.command;

public class LightOffCommand implements Command{
    @Override
    public void execute() {
        System.out.println("Light OFF");
    }
}
