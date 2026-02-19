//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Robot terminator = new Robot("terminator", 180, 1984, "red");
        Robot wallE = new Robot("Wall-E", 120, 2008, "black");
        // System.out.println(terminator);
        // System.out.println(wallE);
        terminator.sayName();
        wallE.sayName();

        // direkte Ausgabe des Rechenergebnisses
        System.out.println(terminator.add(7,5));

        // Zuweisen des Rechenergebnisses an neue Variable "result"
        int result = terminator.add(7, 5);
        System.out.println(result);
        System.out.println(result * 2);

        System.out.println("Lose Power: " + terminator.losePower(10));
        System.out.println("Current Battery: " + terminator.getBatteryPower());
        System.out.println("Robot Name: " + terminator.getName());

        wallE.transferPower(terminator, 44.0f);
        System.out.println("Wall-E: " + wallE.getBatteryPower());
        System.out.println("Terminator: " + terminator.getBatteryPower());
    }
}