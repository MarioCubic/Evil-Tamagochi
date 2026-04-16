
public class Pet {
    private String type;
    private String name;
    private int hunger = 0;
    private int mood = 0;
    private int purity = 0;

    public Pet(String type, String name) {
        this.type = type;
        this.name = name;
    }


    public int getHunger() {
        return hunger;
    }

    public void setHunger(int hunger) {
        if (hunger > 10) hunger = 10;
        if (hunger < 0) hunger = 0;
        this.hunger = hunger;
    }

    public int getMood() {
        return mood;
    }

    public void setMood(int mood) {
        if (mood > 10) mood = 10;
        if (mood < 0) mood = 0;
        this.mood = mood;
    }

    public int getPurity() {
        return purity;
    }

    public void setPurity(int purity) {
        if (purity > 10) purity = 10;
        if (purity < 0) purity = 0;
        this.purity = purity;

    }

    public String getType() {
        return type;
    }

    public String getName() {
        return name;
    }
}
