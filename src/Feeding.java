import java.util.*;

public class Feeding {
    public static ArrayList<Food> catsFood = new ArrayList<>();
    public static ArrayList<Food> dogsFood = new ArrayList<>();
    public static ArrayList<Food> parrotsFood = new ArrayList<>();
    public static boolean isFirstLaunch = true;

    public static void feed(Pet pet) {
        if (isFirstLaunch) fillFood();
        System.out.println("И так у нас есть:\n");
        ArrayList<Food> actualFood;
        switch (pet.getType()) {
            case "Кот":
                actualFood = new ArrayList<>(catsFood);
                break;
            case "Пёс":
                actualFood = new ArrayList<>(dogsFood);
                break;
            case "Попугай":
                actualFood = new ArrayList<>(parrotsFood);
                break;
            default:
                return;
        }
        for (int i = 0; i < actualFood.size(); i++) {
            System.out.println("\t" + i + ". " + actualFood.get(i).getName());
        }

        System.out.println("\nЧем покормим твоего любимца?");
        boolean checkEntry = true;
        while (checkEntry) {
            try {
                int nowFeed = Integer.parseInt(Main.scanner.nextLine());
                System.out.println(foodEffects(actualFood.get(nowFeed), pet));
                if (pet.getType().equals("Кот")) {
                    System.out.println(pet.getName() + " умывается \n+Чистоплотность!");
                    pet.setPurity(pet.getPurity()+4);
                }
                if (foodEffects(actualFood.get(nowFeed), pet).startsWith("🪦"))
                    System.exit(0); //Не костыль а костылище =(
                checkEntry = false;
            } catch (NumberFormatException | IndexOutOfBoundsException f) {
                System.out.println("Неверный ввод");
            }
        }


    }

    public static String foodEffects(Food food, Pet pet) {
        pet.setHunger(pet.getHunger() + food.getSatiety());
        pet.setMood(pet.getMood() + 1);
        pet.setPurity(pet.getPurity() - 1);
        switch (food.getName()) {
            case "Целофановый пакет который пахнет едой":
                return "Теперь готовься доставать торчащий у него их ж*пы пакет... \uD83E\uDD23 \n";
            case "Сырая картофелина":
                return "Хрум-Хрум-Хрум";
            case "Пиво", "Валерьянка":
                pet.setMood(pet.getMood() + 2);
                return "Теперь это бешеное создание разнесет тебе хату \uD83E\uDD74 \n";
            case "Червяк":
                return "Попугай пытался на него поругаться, затем отшвырнул лапой в сторону \uD83E\uDEB1\n";
            case "Косточка":
                return pet.getName() + " смотрит на тебя как на идиота. \nЗачем ему кость?  \uD83E\uDDB4 \n";
            case "Авокадо", "Домашние котлетки с лучком", "Шоколад":

                return "\uD83E\uDEA6 Без лишних слов. " + pet.getType() + " " + pet.getName() + " умер. \uD83E\uDEA6";

            default:
                return "Кажется этот засранец доволен \uD83D\uDE01";

        }


    }

    public static void fillFood() {

        catsFood.add(new Food("Влажный корм", 3));
        catsFood.add(new Food("Сухой корм", 2));
        catsFood.add(new Food("Сырая картофелина", 1));
        catsFood.add(new Food("Косточка", 0));
        catsFood.add(new Food("Валерьянка", 0));
        catsFood.add(new Food("Домашние котлетки с лучком", 0));

        dogsFood.add(new Food("Собачья консерва", 3));
        dogsFood.add(new Food("Сухой корм", 2));
        dogsFood.add(new Food("Печенька для дрессировок", 1));
        dogsFood.add(new Food("Целофановый пакет который пахнет едой", 0));
        dogsFood.add(new Food("Пиво", 0));
        dogsFood.add(new Food("Шоколад", 0));

        parrotsFood.add(new Food("Семечки из зоомагазина", 3));
        parrotsFood.add(new Food("Червяк", 0));
        parrotsFood.add(new Food("Авокадо", 0));
        isFirstLaunch = false;

    }
}
