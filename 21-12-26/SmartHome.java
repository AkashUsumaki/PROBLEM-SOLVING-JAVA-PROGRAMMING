// Abstract Base Class
abstract class SmartDevice {
    // Device ID must remain unchanged throughout operation
    final String deviceId;
    protected String deviceName;
    protected boolean isOn = false;

    SmartDevice(String deviceId, String deviceName) {
        this.deviceId = deviceId;
        this.deviceName = deviceName;
    }

    // Common device identification mechanism - final so subclasses cannot override it
    public final void identifyDevice() {
        System.out.println("Device ID: " + deviceId + " | Name: " + deviceName);
    }

    // Abstract method: behavior when switched ON differs per device
    public abstract void turnOn();

    // Common method to switch OFF
    public void turnOff() {
        isOn = false;
        System.out.println(deviceName + " [" + deviceId + "] is switched OFF.");
    }
}

// Subclass 1: Light
class Light extends SmartDevice {
    private int brightness; // 0 to 100%

    Light(String deviceId, String deviceName, int brightness) {
        super(deviceId, deviceName);
        this.brightness = brightness;
    }

    @Override
    public void turnOn() {
        isOn = true;
        System.out.println(deviceName + " [" + deviceId + "] is ON at " + brightness + "% brightness.");
    }
}

// Subclass 2: Fan
class Fan extends SmartDevice {
    private int speed; // 1 to 5

    Fan(String deviceId, String deviceName, int speed) {
        super(deviceId, deviceName);
        this.speed = speed;
    }

    @Override
    public void turnOn() {
        isOn = true;
        System.out.println(deviceName + " [" + deviceId + "] is ON and rotating at speed level " + speed + ".");
    }
}

// Subclass 3: Air Conditioner
class AirConditioner extends SmartDevice {
    private double temperature;

    AirConditioner(String deviceId, String deviceName, double temperature) {
        super(deviceId, deviceName);
        this.temperature = temperature;
    }

    @Override
    public void turnOn() {
        isOn = true;
        System.out.println(deviceName + " [" + deviceId + "] is ON and cooling to " + temperature + "°C.");
    }
}

// Driver Class
public class SmartHome {
    public static void main(String[] args) {
        SmartDevice light = new Light("DEV-L101", "Living Room Light", 80);
        SmartDevice fan = new Fan("DEV-F202", "Bedroom Fan", 4);
        SmartDevice ac = new AirConditioner("DEV-A303", "Master Bedroom AC", 22.5);

        SmartDevice[] devices = { light, fan, ac };

        System.out.println("=== Smart Home Automation ===");
        for (SmartDevice device : devices) {
            System.out.println("----------------------------------------");
            device.identifyDevice();
            device.turnOn();
            device.turnOff();
        }
    }
}