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

    public Robot(String name, int newHeight, String newColor, int batteryPower){
        this.name = name;
        this.height = newHeight;
        this.buildYear = 2026;
        this.color = newColor;
        this.batteryPower = batteryPower;
    }

    public void sayName(){
        System.out.println("Hallo, mein Name ist " + this.name + "!");
    }

    public int add(int a, int b){
        int result = a + b;
        this.losePower(1);
        return result;
    }

    public double add(double a, double b){
        double result = a + b;
        this.losePower(1);
        return result;
    }

    public double add(double a, double b, double c){
        double result = a + b + c;
        this.losePower(2);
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
        if (name == null || name.isEmpty()){
            //System.err.println("Name can not be empty!");
            // Besser: hier mit Exceptions arbeiten!
            throw new IllegalArgumentException("Name can not be empty");
        }
        this.name = name;
    }

    public int getBuildYear() {
        return buildYear;
    }

    public int getHeight() {
        return height;
    }

//    public void setHeight(int height){
//        if (height > 0){
//            this.height = height;
//        } else {
//            System.err.println("Height has to be greater than 0.");
//        }
//    }

    public void setHeight(int height){
        if (height < 0){
            System.err.println("Height has to be greater than 0.");
            return;
        }
        if (height > 1000){
            System.err.println("Robot does not fit through door!");
            return;
        }
        this.height = height;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color){
        if (color.equalsIgnoreCase("black") ||
        color.equalsIgnoreCase("white") ||
        color.equalsIgnoreCase("grey")){
            System.err.println("Color can not be boring.");
            return;
        }
        this.color = color;
    }

    public void transferPower(Robot target, float energyAmount){
        this.batteryPower -= energyAmount;
        target.batteryPower += energyAmount;
    }
}