public class VacuumRobot extends Robot{

    private int suctionPower;

    public VacuumRobot(String name, int height, int buildYear, String color, int suctionPower){
        super(name, height, buildYear, color); //Robot-Konstruktor
        this.suctionPower = suctionPower;   //spezifisch für VacuumRobot
        //this.name = "a";  //geht nicht, da private field
    }

    public int getSuctionPower(){
        return this.suctionPower;
    }

    public void setSuctionPower(int suctionPower){
        this.suctionPower = suctionPower;
    }

    public void charge(int amount){
        float newBatteryPower = this.getBatteryPower() + amount;
        this.setBatteryPower(newBatteryPower);
    }

    public void clean(){
        System.out.println(this.getName() + " startet Bodenreinigung mit "
        + this.getSuctionPower() + " Watt Saugleistung.");
    }
}
