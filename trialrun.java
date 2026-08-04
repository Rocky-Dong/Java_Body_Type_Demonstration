interface Walk{
    void walk();
}

interface Flirt{
    void flirt();
}

interface Beat{
    void beat();
}

class Humans{
    protected String name;
    protected int sexiness;
    private int iq;

    public Humans(String name, int sexiness, int iq){
        this.name = name;
        this.sexiness = sexiness;
        this.iq = iq;
    }

    public int getIQ(){
        return iq;
    }

    public void setIQ(int iq){
        if(iq<=0){
            System.out.println("Pick another number ya donut, its too low, no negatives");
        } else{
            this.iq = iq;
        }
    }
}

class EctoMorphs extends Humans implements Walk, Flirt, Beat{
    private int weight;

    public EctoMorphs(String name, int sexiness, int iq, int weight){
        super(name, sexiness, iq);
        this.weight = weight;
    }
    
    @Override
    public void walk(){
        sexiness = sexiness + 5;
        System.out.println("Ectomorph walks so sexy, sexiness+");
    }

    @Override 
    public void flirt(){
        sexiness = sexiness + 20;
        System.out.println("Dang, Ectomorph just bagged another girl! +" + sexiness + " sexiness points");
    }

    @Override
    public void beat(){
        System.out.println("People love you even more since you are hot, ur crime was overlooked");
    }

    public int getWeight(){   //GETTER
        return weight;
    }
}

class Mesomorph extends Humans implements Walk, Flirt, Beat{
    private int strength;

    public Mesomorph(String name, int sexiness, int iq, int strength){
        super(name, sexiness, iq);
        this.strength = strength;
    }

    public int getStrength(){
        return strength;
    }

    @Override
    public void walk(){
        sexiness = sexiness + 20;
        System.out.println("People loved ur chisel body type, calls you a chad.");
    }

    @Override
    public void flirt(){
        System.out.println("The girl wants go out with you!");
    }

    @Override
    public void beat(){
        strength = strength + 20;
        System.out.println("You killed the bloke! ur in prison but the judge let u out on bail cuz u look hot");
    }
}

class Endomorph extends Humans implements Walk, Flirt, Beat{
    private String viceRage;

    public Endomorph(String name, int sexiness, int iq, String viceRage){
        super(name, sexiness, iq);
        this.viceRage = viceRage;
    }

    public String getviceRage(){  //Getter
        return viceRage;
    }

    @Override
    public void walk(){
        viceRage = viceRage + 30;
        System.out.println("The ground shakes as you walk, People move out of your way, walking is like exercising to you right now, Vice Rage is charging up...");
    }

    @Override
    public void flirt(){
        System.out.println("The person claims ur harrasing them! cops called");
    }
    
    @Override
    public void beat(){
        System.out.println("You beat the guy to a pulp! the court is claiming ur fists are a deadly weapon");
    }
}


public class topic_23 {
    public static void main(String[] args){

    }
}
