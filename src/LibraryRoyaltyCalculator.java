public class LibraryRoyaltyCalculator {
    public static void main(String[] args) {
        Author olga = new Author("Olga Ravn");
        
        PrintedBook celestinePrinted = new PrintedBook("SKØN", "Celestine", 140, 192);
        olga.addTitle(celestinePrinted);
        
        PrintedBook fagbog = new PrintedBook("Skrivningens anatomi", "FAG", 100,  250);
        olga.addTitle(fagbog);

        AudioBook celestineAudioBook = new AudioBook("SKØN", "Celestine",  192, 420);
        olga.addTitle(celestineAudioBook);
        
        double totalRoyalty = olga.calculateRoyalties();

        System.out.printf("%s: %.2fkr\n", olga.getName(), totalRoyalty);
    }
}
