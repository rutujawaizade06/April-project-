// Base Class
class Device {
    protected String deviceName;
    protected boolean status;

    public Device(String deviceName) {
        this.deviceName = deviceName;
        this.status = false;
    }

    public void turnOn() {
        status = true;
        System.out.println(deviceName + " is ON");
    }

    public void turnOff() {
        status = false;
        System.out.println(deviceName + " is OFF");
    }
}

// Light Class
class Light extends Device {

    public Light() {
        super("Light");
    }
}

// Fan Class
class Fan extends Device {

    public Fan() {
        super("Fan");
    }
}

// Main Class
public class SmartHomeApp {
    public static void main(String[] args) {

        Device light = new Light();
        Device fan = new Fan();

        System.out.println("Smart Home Control\n");

        System.out.println("Turning ON Light");
        light.turnOn();

        System.out.println("\nTurning ON Fan");
        fan.turnOn();

        System.out.println("\nTurning OFF Light");
        light.turnOff();
    }
}