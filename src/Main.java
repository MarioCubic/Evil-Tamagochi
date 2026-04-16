import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static Scanner scanner = new Scanner(System.in);


    public static void main(String[] args) {
        Pet pet = Dialogue.petCreate();
        Dialogue.checkPetStatus(pet);
        int exit = 0;
        while (exit != 1) {
            exit = Dialogue.menu(pet);
            System.out.println("\n" + RandomActions.petRandomAction(pet));
        }
        System.out.println("Спасибо за игру! Надеюсь Ваш питомец не умер в первый день \uD83E\uDD23");
    }


}
