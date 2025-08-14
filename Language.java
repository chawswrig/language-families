public class Language {
    protected String name;
    protected int numSpeakers;
    protected String regionsSpoken;
    protected String wordOrder;

    public Language(){
        //Default contructor
    }

    public Language(String name, int numSpeakers, String regionsSpoken, String wordOrder){
        this.name = name;
        this.numSpeakers = numSpeakers;
        this.regionsSpoken = regionsSpoken;
        this.wordOrder = wordOrder;
    }

    public void getInfo(){
        System.out.println(name + " is spoken by approximately " 
                            + numSpeakers + " people mainly in "
                            + regionsSpoken + ".");
        System.out.println("The language follows the " + wordOrder + " pattern.");
    }

    public static void main(String[] args){
        Mayan kiche = new Mayan("Ki'che", 10000);
        kiche.getInfo();

        SinoTibetan japanese = new SinoTibetan("Japanese", 1000000);
        japanese.getInfo();
        
        SinoTibetan chinese = new SinoTibetan("Chinese", 1000000000);
        chinese.getInfo();
    }
}
