public class Robot {
    private String name;
    //public int buildYear;   //schlechte Praxis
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
        return this.batteryPower;
    }

    public void setBatteryPower(float batteryPower){
        if (batteryPower > 0.0){
            this.batteryPower = batteryPower;
        }
        // TODO: wenn batteryPower unter 0, Fehler erzeugen
        System.err.println("BatteryPower must be greater than 0.");
    }

    public String getName(){
        return this.name;
    }

    public void setName(String name){
        this.name = name;
    }

    public int getBuildYear() {
        return buildYear;
    }

    public int getHeight() {
        return height;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color){
        this.color = color;
    }

    public void transferPower(Robot target, float energyAmount){
        this.batteryPower -= energyAmount;
        target.batteryPower += energyAmount;
    }
}