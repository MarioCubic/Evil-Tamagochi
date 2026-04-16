public class Food {
    private String name;
    private int satiety;

    public Food(String name, int satiety){
        this.name = name;
        this.satiety = satiety;
    }

    public String getName() {
        return name;
    }

    public int getSatiety() {
        return satiety;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSatiety(int satiety) {
        if(satiety<0) satiety = 0;
        if(satiety>3) satiety = 3;
        this.satiety = satiety;
    }
}
