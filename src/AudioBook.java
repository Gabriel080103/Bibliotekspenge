public class AudioBook extends Title{
    private int durationInMinutes;
    private int copies;

    public AudioBook(String literaturType, String title, int copies, int durationInMinutes) {
        super(literaturType, title);
        this.copies = copies;
        this.durationInMinutes = durationInMinutes;
    }
    @Override
    public double calculatePoints(){
    return (durationInMinutes *0.5)* convertLiteratureType() * copies;
    }


}
