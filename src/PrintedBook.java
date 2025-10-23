public class PrintedBook extends Title{
    private int pages;
    private int copies;

    public PrintedBook(String literaturType, String title, int pages, int copies) {
        super(literaturType, title);
        this.pages = pages;
        this.copies = copies;
    }
    @Override
    public double calculatePoints(){
        return pages * convertLiteratureType() * copies;

    }



}
