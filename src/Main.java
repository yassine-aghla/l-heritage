//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Chien chien = new Chien(1,"dog1");
        Chien chien2 = new Chien(2,"dog2");

        try {
            chien.add("dog3");
        } catch (RuntimeException e) {
            System.out.println(e.getMessage());
        }

        chien.afficher();

    }
}