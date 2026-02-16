import java.util.ArrayList;
import java.util.HashMap;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        ArrayList<fighter> party = new ArrayList<>();
        party.add(new Eleven("Eleven", 14, 40, 80));
        party.add(new Steve("Steve", 17, 45, 60));
        party.add(new Hopper("Hopper", 42, 60, 90));

        Demogorgon boss = new Demogorgon("Demogorgon", 0, 70, 70);

        for (fighter f : party) {
            boss.receiveDmg = 70;
        }

        HashMap<String,CharacterBase> ordPerso = new HashMap<>();
        ArrayList lstSencilla = new ArrayList();


        Eleven HashMap
    }
}
