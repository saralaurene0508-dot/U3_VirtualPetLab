// Part B

public class VirtualPetB {
    final String name;
    private int energyLevel;
    private int happinessLevel;
    private int weight;
    private int years;
    private int months;

    public VirtualPetB(String name) {
        this.name = name;
        this.weight = 5;
    }

    public String getName() {
        return name;
    }

    public String toString() {
        return "Bubba's Information: " + "\n Energy: " + energyLevel + "\n Happiness: " + happinessLevel + "\n Weight: " + weight + "g\n" +
                "Age: " + months + " months and " + years + " years";
    }

    public void feed(Food food) {
        int energy = food.getEnergyIncrease();
        int happiness = food.getHappinessIncrease();
        int weightAdded = food.getWeightGain();
        if((10>=energyLevel+energy) && energyLevel>=0){
            energyLevel += energy;
        }
        if((10>=happinessLevel+happiness) && (happinessLevel+happiness >=0)){
            happinessLevel += happiness;
        }
        if(5<=weight){
            weight += weightAdded;
        }
    }

    public int getEnergyLevel() {
        return energyLevel;
    }

    public int getHappinessLevel() {
        return happinessLevel;
    }

    public boolean play(Game game) {
        int weight1 = game.getWeightDecr();
        boolean won = game.isWinner();
        int happy = game.getHappinessIncr();
        if(5<weight){
            weight -= weight1;
        }
        if (won) {
            if((10>= happinessLevel+happy) && happinessLevel >=0) {
                happinessLevel += happy;
            }
        }
        else{
            if(10>=happinessLevel && (happinessLevel-happy>0)) {
                happinessLevel -= happy;
            }
        }
        return won;
    }
    public void updateStatus() {
        if (10 >= happinessLevel && happinessLevel > 0) {
            happinessLevel--;
        }
        if (energyLevel > 5) {
            energyLevel--;
        }
        months++;
        if (months%12==0) {
            years++;
            months -= 12;
        }
    }
}
