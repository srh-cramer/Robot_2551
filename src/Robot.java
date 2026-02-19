public class Robot {
    private String name;
    private int buildYear;
    private int height;
    private String color;
    private float batteryPower;

    public Robot(String name, int newHeight, int buildYear, String newColor){
        this.name = name;
        this.height = newHeight;
        this.buildYear = buildYear;
        this.color = newColor;
        this.batteryPower = 100.00f;
    }

    //hier mehr Methoden
    public void sayName(){
        System.out.println("Hallo, mein Name ist " + this.name + "!");
    }

    public int add(int a, int b){
        int result = a + b;
        this.losePower(1);
        return result;
    }

    public float losePower(int amount){
        this.batteryPower -= amount;
        // this.batteryPower -= 1;
        // this.batteryPower = this.batteryPower - 1;
        return this.batteryPower;
    }

    public float getBatteryPower(){
        return batteryPower;
    }

    public String getName(){
        return name;
    }

    public void transferPower(Robot target, float energyAmount){
        this.batteryPower -= energyAmount;
        target.batteryPower += energyAmount;
    }
}