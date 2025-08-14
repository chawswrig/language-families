public class SinoTibetan extends Language{

    public SinoTibetan(String name, int numSpeakers) {
        super(name, numSpeakers, "Asia", "subject-object-verb");
        if(name.indexOf("Chinese") != -1){
            this.wordOrder = "subject-verb-object";
        }
    }

}