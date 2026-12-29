package inheritance;
// encapsulation
public class Car {
    private String model;
    private String color;
    private String engineCode;
    private int maxSpeed;

    // constructor
    public Car(){
        this.model = "KZ1375";
        this.color = "yello";
        this.engineCode = "E202026L";
    }

    // Getter
    public String getModel(){
        return this.model;
    }

    public String getColor(){
        return this.color;
    }

    public String getEngineCode(){
        return this.engineCode;
    }

    public void setMaxSpeed(int speed){
        this.maxSpeed = speed;
    }
    // Setter
    public void setModel(String model){ this.model = model; }
    public void setColor(String color){this.color = model;}
    public void setEngineCode(String engineCode){this.engineCode = engineCode;}

    public int getMaxSpeed(){
        return this.maxSpeed;
    }

}
