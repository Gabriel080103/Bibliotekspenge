public abstract class Title{
    protected String title;
    protected String literaturType;
   protected static final double RATE = 0.067574;

    public Title(String literaturType, String title) {
        this.literaturType = literaturType;
        this.title = title;
    }
    public double calculateRoyalty(){
        return calculatePoints() * RATE;
    }
    public abstract double calculatePoints();

    protected double convertLiteratureType(){
        return switch (literaturType.toUpperCase()){
            case "BI" -> 3.0;
            case "TE" -> 3.0;
            case "LYRIK" -> 6.0;
            case "SKØN" -> 1.7;
            case "FAG" -> 1.0;
            default -> 1.0;
        };
    }


}
