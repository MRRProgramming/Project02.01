import java.io.File;
import java.util.ArrayList;
import java.util.Scanner;

public class FileIO {
    public static void main(String[] args) {
        ArrayList<String> words = new ArrayList<>();
        try {
            Scanner in = new Scanner(new File("words_all_os.txt"));
            while(in.hasNextLine()) {
                words.add(in.nextLine());
            }
            in.close();
            for(int i = 0; i < 6; i++) {
                System.out.println(words.get((int)(Math.random()* words.size())));
            }
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }
}
