import java.util.Stack;

public class D7E1 {

    // Интерфейс команды
    interface ICommand {
        void execute();
        void undo();
    }

    static class Light {
        public void turnOn() {
            System.out.println("Свет включен");
        }

        public void turnOff() {
            System.out.println("Свет выключен");
        }
    }

    static class Door {
        public void open() {
            System.out.println("Дверь открыта");
        }

        public void close() {
            System.out.println("Дверь закрыта");
        }
    }

    static class Thermostat {
        public void increaseTemp() {
            System.out.println("Температура повышена");
        }

        public void decreaseTemp() {
            System.out.println("Температура понижена");
        }
    }


    static class LightOnCommand implements ICommand {
        private Light light;

        public LightOnCommand(Light light) {
            this.light = light;
        }

        public void execute() {
            light.turnOn();
        }

        public void undo() {
            light.turnOff();
        }
    }

    static class LightOffCommand implements ICommand {
        private Light light;

        public LightOffCommand(Light light) {
            this.light = light;
        }

        public void execute() {
            light.turnOff();
        }

        public void undo() {
            light.turnOn();
        }
    }

    static class OpenDoorCommand implements ICommand {
        private Door door;

        public OpenDoorCommand(Door door) {
            this.door = door;
        }

        public void execute() {
            door.open();
        }

        public void undo() {
            door.close();
        }
    }

    static class CloseDoorCommand implements ICommand {
        private Door door;

        public CloseDoorCommand(Door door) {
            this.door = door;
        }

        public void execute() {
            door.close();
        }

        public void undo() {
            door.open();
        }
    }

    static class IncreaseTempCommand implements ICommand {
        private Thermostat thermostat;

        public IncreaseTempCommand(Thermostat thermostat) {
            this.thermostat = thermostat;
        }

        public void execute() {
            thermostat.increaseTemp();
        }

        public void undo() {
            thermostat.decreaseTemp();
        }
    }

    static class DecreaseTempCommand implements ICommand {
        private Thermostat thermostat;

        public DecreaseTempCommand(Thermostat thermostat) {
            this.thermostat = thermostat;
        }

        public void execute() {
            thermostat.decreaseTemp();
        }

        public void undo() {
            thermostat.increaseTemp();
        }
    }

    static class Invoker {
        private Stack<ICommand> history = new Stack<>();

        public void executeCommand(ICommand command) {
            command.execute();
            history.push(command);
        }

        public void undoCommand() {
            if (history.isEmpty()) {
                System.out.println("Нет команд для отмены");
                return;
            }

            ICommand command = history.pop();
            command.undo();
        }
    }


    public static void main(String[] args) {

        Light light = new Light();
        Door door = new Door();
        Thermostat thermostat = new Thermostat();

        ICommand lightOn = new LightOnCommand(light);
        ICommand openDoor = new OpenDoorCommand(door);
        ICommand increaseTemp = new IncreaseTempCommand(thermostat);

        Invoker invoker = new Invoker();

        System.out.println("Выполнение команд");

        invoker.executeCommand(lightOn);
        invoker.executeCommand(openDoor);
        invoker.executeCommand(increaseTemp);

        System.out.println("\nОтмена команд");

        invoker.undoCommand();
        invoker.undoCommand();
        invoker.undoCommand();
        invoker.undoCommand();

    }
}