import com.sun.security.jgss.GSSUtil;

class Car extends Vehicle{
    private String name;
}

class Vehicle {
    private String model;
    private int maxSpeed;

    public void start(){
        System.out.println("Vehicle Started.");
    }

    public void setModel(String model){
        this.model = model;
    }

    public String getModel(){
        return this.model;
    }

    public void setMaxSpeed(int speed){
        this.maxSpeed = speed;
    }

    public int getMaxSpeed(){
        return this.maxSpeed;
    }
}

public class TestVehicle {
    public static void main(String[] args){
        Car c = new Car();
        c.setModel("XZ30M");
        System.out.println(c.getModel());

        c.setMaxSpeed(700);
        System.out.println(c.getMaxSpeed());
    }
}
