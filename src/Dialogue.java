
public class Dialogue {
    static boolean isFirst = true;

    public static Pet petCreate() {
        int type = 0;

        String name = "";
        String[] typeArr = {"Кот", "Пёс", "Попугай"};
        boolean checkEntry = true;
        while (checkEntry) {
            System.out.println("Давай создадим твоего питомца");
            System.out.println("Кто тут у нас? \n \t1.Кот \n \t2.Пес \n \t3.Попугай");
            try {
                int entryType = Integer.parseInt(Main.scanner.nextLine());
                if (entryType > 3 || entryType <= 0) {
                    System.out.println("1, 2 или 3!!! Неужели это так сложно?\nВ этой игре ты не можешь завести хомяка.\nСмирись с этим!\n");
                } else {
                    type = entryType;
                    checkEntry = false;
                }
            } catch (NumberFormatException e) {
                System.out.println("1, 2 или 3!!! Неужели это так сложно?\nВ этой игре ты не можешь завести хомяка.\nСмирись с этим!\n");
            }
        }
        while (name.isEmpty()) {
            System.out.println("Как ты его назовешь?");
            name = Main.scanner.nextLine();
        }
        return new Pet(typeArr[type - 1], name);


    }

    public static void checkPetStatus(Pet pet) {
        if (isFirst) {
            System.out.println("И так у тебя есть " + pet.getType() + " по имени " + pet.getName() + "\n");
        }
        isFirst = false;

        System.out.println("Жизненные показатели твоего " + pet.getName() + ":");
        System.out.println("Сытость:        " + levelBar(pet.getHunger()));
        System.out.println("Настроение:     " + levelBar(pet.getMood()));
        System.out.println("Чистоплотность: " + levelBar(pet.getPurity()));
    }

    public static void pause(int pause) {
        try {
            Thread.sleep(pause);
        } catch (InterruptedException ignored) {
        }
    }

    public static int menu(Pet pet) {


        System.out.println("Выберете действие:");
        System.out.println("\t0. Покормить \uD83C\uDF56");
        System.out.println("\t1. Погладить \uD83E\uDEF2");
        System.out.println("\t2. Поиграть \uD83E\uDD4E");
        System.out.println("\t3. Искупать \uD83D\uDEBF");
        System.out.println("\t4. Проверить состояние \uD83C\uDF9A️");
        System.out.println("\t5. Уложить спать \uD83D\uDCA4");
        System.out.println("\t6. Завершить игру \uD83D\uDD1A");

            int action = 0;
            boolean checkEntry = true;
            while (checkEntry) {
                try {
                    action = Integer.parseInt(Main.scanner.nextLine());
                    checkEntry = false;

                } catch (NumberFormatException e) {
                    System.out.println("Неверный ввод");
                }
                switch (action) {
                    case 0:
                        Feeding.feed(pet);
                        return 0;
                    case 1:
                        System.out.println(ActionsWithPet.touchPet(pet));
                        return 0;
                    case 2:
                        System.out.println(ActionsWithPet.play(pet));
                        return 0;
                    case 3:
                        System.out.println(ActionsWithPet.wash(pet));
                        return 0;
                    case 4:
                        Dialogue.checkPetStatus(pet);
                        return 0;
                    case 5:
                        ActionsWithPet.sleep(pet);
                        return 0;
                    case 6:
                        return 1;
                    default:
                        System.out.println("Неверный ввод");

                }
            }
        return 1;
    }


    public static String levelBar(int level) {
        String bar = "[          ]";
        StringBuilder sb = new StringBuilder(bar);
        for (int i = 1; i <= level; i++) {
            sb.setCharAt(i, '#');
        }
        bar = sb.toString();

        return bar;
    }}


