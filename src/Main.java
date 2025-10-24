//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Programmer p1 = new Programmer("Aliza", "Programmer", "Google");
        Dancer d1 = new Dancer("Aigerim", "Dancer", "ArtDance");
        Singer s1 = new Singer("Ermek", "Singer", "MelodyBand");

        System.out.println(p1.toString());
        p1.learn();
        p1.coding();

        System.out.println("\n" + d1.toString());
        d1.walk();
        d1.dancing();

        System.out.println("\n" + s1.toString());
        s1.singing();
        s1.playGuitar();







    }
}