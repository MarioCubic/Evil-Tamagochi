import java.util.Random;

public class RandomActions {
    static Random random = new Random();

    public static String petRandomAction(Pet pet) {
        switch (pet.getType()) {
            case "Кот":
                return pet.getName() + " " + catActions(pet);
            case "Пёс":
                return pet.getName() + " " + dogActions(pet);
            case "Попугай":
                return pet.getName() + " " + parrotActions(pet);
            default:
                return " ";
        }
    }

    private static String parrotActions(Pet pet) {
        final int MAX_ACTIONS = 8;
        int action = random.nextInt(MAX_ACTIONS);
        switch (action) {
            case 0:
                return "летает по комнате\n";
            case 1:
                return "пытается повторить ругательство за Вами\n";
            case 2:
                return "продумывает план устранения Вашего резинового утёнка в ванной\n";
            case 3:
                return "зачитал что-то из русского рэпа.\nНе оставляйте вашего попугая наедине с умной колонкой\n";
            case 4:
                return "начинает танцевать под Фредди Меркьюри. \nКажется его музыкальный вкус не так уж плох\n";
            case 5:
                pet.setPurity(pet.getPurity() + 1);
                return "сидит на жердочке и чистит пёрышки\n+Чистоплотность";
            case 6:
                pet.setPurity(pet.getPurity() - 1);
                return "в очередной раз обгадил занавеску.\n-Чистоплотность";
            case 7:
                return "любуется собой в зеркале";
            default:
                return " ";
        }
    }

    private static String dogActions(Pet pet) {
        final int MAX_ACTIONS = 8;
        int action = random.nextInt(MAX_ACTIONS);

        switch (action) {
            case 0:
                return "виляет хвостиком\n";
            case 1:
                return "заглядывает Вам в глаза и вертит головой, пытаясь Вас понять\n";
            case 2:
                return "гоняется за своим хвостом\n";
            case 3:
                return "нюхает под хвостом кота.\nТАК СТОП! Чей кот?!\n";
            case 4:
                return "пытается совокупиться с Вашей ногой\n";
            case 5:
                pet.setPurity(pet.getPurity() - 1);
                return "ест свои какашки\n -Чистоплотность\n";
            case 6:
                pet.setMood(pet.getMood() + 1);
                return "смотрит телевизор \nОн сам научился его включать? Любопытно...\n+Настроение\n";
            case 7:
                return "принес Вам в зубах книгу \"Грокаем Алгоритмы\" \nЭто знак!";
            default:
                return " ";
        }

    }


    private static String catActions(Pet pet) {
        final int MAX_ACTIONS = 8;
        int action = random.nextInt(MAX_ACTIONS);

        switch (action) {
            case 0:
                return "мурлычит\n";
            case 1:
                return "мяукает\n";
            case 2:
                return "понюхав Ваш носок встает на дыбы и убегает\n";
            case 3:
                return "вылизывает бубенчики (или то что там когда-то было)\n";
            case 4:
                pet.setPurity(pet.getPurity() - 1);
                return "срыгивает шерсть на ковер\n-Чистоплотность\n";
            case 5:
                return "встает в боевую позу и смотрит в угол комнаты. А в углу то ничего нет...\nПо крайней мере, как Вам кажется.\n";
            case 6:
                pet.setPurity(pet.getPurity() + 1);
                return "умывает мордочку\n+Чистоплотность\n";
            case 7:
                return "безудержно тыгыдыкает";
            default:
                return " ";
        }

    }

    public static String humanActions() {
        final int MAX_ACTIONS = 6;
        int action = random.nextInt(MAX_ACTIONS);

        switch (action) {
            case 0:
                return "Вы садитесь за ноут и продолжаете практиковаться в Java\n";
            case 1:
                return "Вы идете на кухню налить воды но поскальзываетесь на какашках своего питомца и падаете\n";
            case 2:
                return "Снова открываете холодильник, что бы проверить не появилось ли там чего то новенького\n";
            case 3:
                return "Включаете телевизор, там идет очередное шоу на ТНТ, выключаете телевизор, и выкладываете объявление о его продаже\n";
            case 4:
                return "Зачем-то напеваете песни Бузовой\n";
            case 5:
                return "\"М, ага, на канал зайди ко мне...\" да как же это заело в голове!\n";
            case 6:
                return "Выходите на крыльцо и встречаете соседскую собаку, она радостно виляет Вам хвостом!\n";

            default:
                return " ";
        }
    }
}
