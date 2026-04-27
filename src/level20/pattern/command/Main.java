package level20.pattern.command;

public class Main {
    /*Command — паттерн, инкапсулирующий запрос как объект, позволяя передавать действия как параметры.*/
    public static void main(String[] args) {

        RemoteControl remoteControl = new RemoteControl();
        remoteControl.setCommand(new LightOffCommand());

        remoteControl.pressButton();


        remoteControl.setCommand(new LightOnCommand());
        remoteControl.pressButton();

    }
}
