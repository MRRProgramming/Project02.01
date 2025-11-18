import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

/**
 * Takes input form a .txt file, converts numbers' bases,
 * prints them out, and creates a document to put outputs
 * @version 11.17.25
 * @author mradhakrishnan
 * <b>Note</b> for Mr. Cochran: TODO maximize code coverage, give some unsanitized data
 * from unsanitized_base_conversion(1).txt"
 * && Try to break me code, even flint can't do it
 *
 */
public class BaseConverter {
    private final String alphaNum = "0123456789ABCDEF";
    // Convert a String num in fromBase to base-10 int.
    /**
     * Converts a string num in Base-10 to a num in base toBase
     * @param num a base 10 decimal string
     * @param toBase the base we are convering the num to
     * @return the int number converted to base toBase
     */
    public String intToStr(int num, int toBase) {
        String cNum = "";
        if (num==0) return "0";
        while (num > 0) {
            cNum = alphaNum.charAt(num % toBase) + cNum;
            num /= toBase;
        }
        return cNum;
    }

    /**
     * checks if a num is in base fromBase
     * @param num String number that we are checking
     * @param fromBase int base that we are checking if num is in
     * @return boolean whether or not num is in the right base
     */
    public Boolean isNumBaseRight(String num, int fromBase) {
        for (int i = 0; i < num.length(); i++) {
            if (alphaNum.indexOf(num.charAt(i)) == -1 || alphaNum.indexOf(num.charAt(i)) >= fromBase)
                return false;
        } return true;
    }
    // Opens the file stream, inputs data one line at a time, converts, prints
// the result to the console window and writes data to the output stream.
    public void inputConvertPrintWrite() {
        Scanner in = null;
        PrintWriter pw = null;
            try {
                in = new Scanner(new File("testVal.txt"));
                pw = new PrintWriter(new FileWriter("converted.dat"));
                String[] temp;
                int toBase;
                int fromBase;
                String newVal = "";
                while (in.hasNextLine()) {
                    try {
                        temp = in.nextLine().split("\t");
                        for (int i = 0; i < temp.length; i++) {
                            temp[i] = temp[i].trim();
                        }
                        if (temp.length != 3 || temp[0] == "" || temp[1] == "" || temp[2] == "") {
                            System.out.println("Invalid number of inputs");
                            continue;
                        }
                        if (Integer.parseInt((temp[1])) > 16 || Integer.parseInt((temp[1])) < 2) {
                            System.out.println("Invalid input base " + temp[1]);
                            continue;
                        } else if (Integer.parseInt(temp[2]) > 16 || Integer.parseInt(temp[2]) < 2) {
                            System.out.println("Invalid output base " + temp[2]);
                            continue;
                        }
                        fromBase = Integer.parseInt((temp[1]));
                        toBase = Integer.parseInt(temp[2]);
                        if (!isNumBaseRight(temp[0], fromBase))
                            System.out.println("Invalid input number " + temp[0] + " base " + fromBase);
                        else {
                            newVal = intToStr(strToInt(temp[0], temp[1]), toBase);
                            System.out.println(temp[0] + " base " + temp[1] + " = " + intToStr(strToInt(temp[0], temp[1]), toBase) + " base " + temp[2]);
                            pw.println(temp[0] + "\t" + temp[1] + "\t" + newVal + "\t" + temp[2]);
                        }

                    } catch (NumberFormatException e) {
                        System.out.println("Invalid base: Non-numberic Base");
                        continue;
                    }
                }
                in.close();
                pw.close();
                // TODO: EXTRA JFileChooser, but don't open at your root directory
                // open inside the /datafiles subdirectory
            } catch (Exception e) {
                e.printStackTrace();
            }
    }

    // Main method for class BaseConverter. Yours should look just like this!
    public static void main(String[] args) {
        BaseConverter app = new BaseConverter();
        app.inputConvertPrintWrite();
    }

    /**
     * convert a String num in fromBase to base-10 int
     *
     * @param num      the existing number
     * @param fromBase the esitsing base MUST be 2-16 otherwise toss it in main
     * @return the number in the fromBase to a base-10 int
     */
    public int strToInt(String num, String fromBase) {
        int newNum = 0;
        for (int i = 0; i < num.length(); i++) {
            newNum += (int) (alphaNum.indexOf(num.charAt(num.length() - (1 + i))) * Math.pow((Integer.parseInt(fromBase)), i));
        }
        return newNum;
    }
}