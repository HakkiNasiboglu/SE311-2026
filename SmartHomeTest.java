import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

interface Switchable {
    void turnOn();
    void turnOff();
    int getEnergyRating();
}

interface RecorderDevice {
    void recordVideo();
}

abstract class Device{
    private int energyRating;

    public Device(int energyRating) {
        this.energyRating = energyRating;
    }

   public int getEnergyRating(){
        return energyRating;
   }
}

class SecurityCamera implements RecorderDevice, Switchable {
    public int getEnergyRating() {
        return 50; // Watts
    }

    @Override
    public void turnOn() {
        System.out.println("Camera is active.");
    }

    @Override
    public void turnOff() {
        System.out.println("Camera is off.");
    }

    @Override
    public void recordVideo() {
        System.out.println("Recording suspicious activity... SAVED.");
    }
}

class SmartLight implements Switchable {
    public int getEnergyRating() {
        return 10; // Watts
    }

    @Override
    public void turnOn() {
        System.out.println("Light is ON. Brightness max.");
    }

    @Override
    public void turnOff() {
        System.out.println("Light is OFF.");
    }
}

class SmartThermostat implements Switchable {
    public int getEnergyRating(){
        return 20; // Watts
    }

    @Override
    public void turnOn() {
        System.out.println("Thermostat is on.");
    }

    @Override
    public void turnOff() {
        System.out.println("Thermostat is off.");
    }
}


class CentralHub {

    public CentralHub(List<Switchable> devices){
        this.devices = devices;
    }

   private List<Switchable> devices;

    public void activateSystem(String command) {
        System.out.println("Hub received command: " + command);
        connectToWifi();

        for(Switchable device: devices){
            device.turnOn();
        }

        double cost = calculateEnergyCost();
        if (cost > 5.0) {
            System.out.println("Warning: High energy consumption detected.");
        } else {
            System.out.println("System running efficiently.");
        }
    }

    public void connectToWifi() {
        System.out.println("Hub connected to WiFi.");
    }


    public double calculateEnergyCost() {
        double costPerWatt = 0.15;
        double totalCost = 0;

        for(Switchable device: devices){
            totalCost = totalCost + device.getEnergyRating() * costPerWatt;
        }

        return totalCost;
    }
}

public class SmartHomeTest {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter command: ");
        String cmd = scanner.next();

        List<Switchable> devices = new ArrayList<>();
        devices.add(new SecurityCamera());
        devices.add(new SmartLight());
        devices.add(new SmartThermostat());

        CentralHub hub = new CentralHub(devices);

        hub.activateSystem(cmd);
    }
}
