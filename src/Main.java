//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Robot terminator = new Robot("terminator", 180, 1984, "red");
        Robot wallE = new Robot("Wall-E", 120, 2008, "black");
        // System.out.println(terminator);
        // System.out.println(wallE);
//        terminator.sayName();
//        wallE.sayName();
//
//        // direkte Ausgabe des Rechenergebnisses
//        System.out.println(terminator.add(7,5));
//
//        // Zuweisen des Rechenergebnisses an neue Variable "result"
//        int result = terminator.add(7, 5);
//        System.out.println(result);
//        System.out.println(result * 2);
//
//        System.out.println("Lose Power: " + terminator.losePower(10));
//        System.out.println("Current Battery: " + terminator.getBatteryPower());
//        System.out.println("Robot Name: " + terminator.getName());
//
//        wallE.transferPower(terminator, 44.0f);
//        System.out.println("Wall-E: " + wallE.getBatteryPower());
//        System.out.println("Terminator: " + terminator.getBatteryPower());
//
//        System.out.println(terminator.getBuildYear());
//        int terminatorBuildYear = terminator.getBuildYear();
//        //System.out.println(terminator.buildYear);   // schlechte Praxis
//        // bei public attributen können wir von außen den Wert ändern
//        // ohne dass man es mitbekommt
//        //terminator.buildYear = 2050;
//        //System.out.println(terminator.buildYear);
//
//        terminator.setName("Terminator2");
//        System.out.println(terminator.getName());
//        terminator.setBatteryPower(-17.0f);
//
//        wallE.setColor("Black");
//        wallE.setColor("pink");
//        System.out.println(wallE.getColor());
//
//        // Versuche Namensänderung, fange Fehlerfall ab:
//        try {
//            wallE.setName(null);
//        } catch (IllegalArgumentException e){
//            System.out.println("Fehler beim Ändern des Namens: " + e.getMessage());
//        }
//
//        System.out.println(wallE.getName());
//
//        Robot optimusPrime = new Robot("Optimus Prime", 300, "blue", 1000);
//        System.out.println(optimusPrime.add(4.2, 4.9));
//        System.out.println(optimusPrime.add(5,7.2, 3));

        VacuumRobot luke = new VacuumRobot("Luke FloorWalker", 12, 2025, "white", 9001);
        luke.clean();
        terminator.clean();
    }
}