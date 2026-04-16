import java.util.Scanner;

public class ActionsWithPet {


    public static String touchPet(Pet pet) {
        switch (pet.getType()) {
            case "Кот":
                return "Вы гладите " + pet.getName() + " он мурлычит и клубочком засыпает у Вас на коленях";
            case "Пёс":
                return "Вы гладите " + pet.getName() + " он радостно виляет хвостом, и зажмуривает глаза от удовольствия";
            case "Попугай":
                return "Еще не понятно вы гладите " + pet.getName() + " или пернатый сам залезает Вам в ладонь";
            default:
                return " ";
        }
    }

    public static String play(Pet pet) {
        pet.setMood(pet.getMood() + 2);
        pet.setPurity(pet.getPurity() - 2);
        Toy toy = new Toy();
        switch (pet.getType()) {
            case "Пёс":
                return "Вы бросаете для " + pet.getName() + " " + toy.getDogsToy() + " и " + pet.getName() + " радостно несет Вам его обратно!";


            case "Кот":
                return "Вы дали своему питомцу по имени " + pet.getName() + "\n" + "игрушку " + toy.getCatsToy() + ".\n" + "Лежебока изображает из себя грозного хищника!";

            case "Попугай":
                return "Ваш " + pet.getName() + " обожает летать через " + toy.getParrotsToy();

            default:
                return " ";
        }
    }

    public static String wash(Pet pet) {
        pet.setPurity(10);
        switch (pet.getType()) {
            case "Пёс":
                pet.setMood(pet.getMood() + 1);
                return pet.getName() + " обожает купаться! Вот только, закончив водные процедуры, он окатил Вас с ног до головы стряхивая шерстку! \nТеперь купаться пора Вам!";
            case "Кот":
                pet.setMood(pet.getMood() - 1);
                return "Руки расцарапаны, стены ванной залиты Вашей кровищей, теперь " + pet.getName() + " чистый но мокрый убегает от Вас и фена который у Вас в руке";
            case "Попугай":
                pet.setMood(pet.getMood() + 1);
                return pet.getName() + " встал под струю воды и поёт в душе песни Егора Летова";
            default:
                return " ";
        }

    }

    public static void sleep(Pet pet) {
        for (int i = 0; i < 3; i++) {
            System.out.print("ZzZz...");
            Dialogue.pause(1000);
        }
        System.out.println(" В своем сне " + RandomActions.petRandomAction(pet) + "\n");
        Dialogue.pause(1000);
        boolean checkEntry = true;
        int action = 0;
        while (checkEntry) {
            System.out.println("Чем займемся?\n \t0. Заняться своими делами \t1. Разбудить питомца");
            try {
                action = Integer.parseInt(Main.scanner.nextLine());
                if (action > 2 || action < 0) {
                    System.out.println("Неверный ввод");
                } else {
                    switch (action) {
                        case 0:
                            System.out.println(RandomActions.humanActions());
                            break;
                        case 1:
                            wakeUp(pet);
                            checkEntry = false;

                    }
                }
            } catch (NumberFormatException e) {
                System.out.println("Неверный ввод");
            }
        }
    }

    public static void wakeUp(Pet pet) {
        boolean checkEntry = true;
        while (checkEntry) {
            int action = 0;
            Scanner scanner = new Scanner(System.in);
            System.out.println("\t 0. Разбудить громко\n \t 1. Разбудить ласково");
            try {
                action = Integer.parseInt(scanner.nextLine());
                if (action > 2 || action < 0) {
                    System.out.println("Неверный ввод");
                } else {
                    switch (action) {
                        case 0:
                            pet.setPurity(pet.getPurity() - 3);
                            pet.setMood(pet.getMood() - 5);
                            System.out.println("С прошлого футбольного матча у Вас остался фанатский гудок и...");
                            System.out.println("...вы им воспользовались.\n" + pet.getName() + " вскакивает в ужасе, роняет какашку и убегает!\n");
                            checkEntry = false;
                            break;
                        case 1:
                            pet.setMood(pet.getMood() + 3);
                            pet.setHunger(pet.getHunger() + 1);
                            System.out.println("Вы ласково гладите питомца, он учуял вкусняшку у вас в руке, просыпается и съедает ее.\n");
                            checkEntry = false;
                            break;
                    }
                }
            } catch (NumberFormatException e) {
                System.out.println("Неверный ввод");
            }
        }
    }
}

