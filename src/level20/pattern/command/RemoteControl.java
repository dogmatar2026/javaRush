package level20.pattern.command;

public class RemoteControl {
    private Command command;

    public void setCommand(Command command) {
        this.command = command;
    }

   public void pressButton(){
        command.execute();
    }
}
