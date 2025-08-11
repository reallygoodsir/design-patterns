
package patterns.gof.behavioral.command;

public class Main {
    public static void main(String[] args) {
        Light light = new Light();

        Command lightsOn = new LightOnCommand(light);
        Command lightsOff = new LightOffCommand(light);

        RemoteControl remote = new RemoteControl();

        remote.setCommand(lightsOn);
        remote.pressButton(); // Light is ON

        remote.setCommand(lightsOff);
        remote.pressButton(); // Light is OFF
    }
}
