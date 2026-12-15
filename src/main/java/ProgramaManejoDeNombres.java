import java.util.Scanner;

public class ProgramaManejoDeNombres {

    public static void main(String[] args) {
        String gael = args[0];
        String eduardo = args[1];
        String edward = args[2];

//        Scanner scanner =  new Scanner(System.in);
//        System.out.println("Ingrese el primer nombre");
//        String oneName = scanner.nextLine();
//        System.out.println("Ingrese el segundo nombre");
//        String secondName = scanner.nextLine();
//        System.out.println("Ingrese el tercer nombre");
//        String threeName = scanner.nextLine();

        String letter = String.valueOf(args[0].charAt(1));
        String letterTwo = String.valueOf(args[1].charAt(1));
        String letterThree = String.valueOf(args[2].charAt(1));
        String upperCaseLetter = letter.toUpperCase();
        String upperCaseLetterTwo = letterTwo.toUpperCase();
        String upperCaseLetterThree = letterThree.toUpperCase();

        //-----------------------------------------------------------------------------

        String ultimateLetter = gael.substring(gael.length()-2);
        String ultimateLetterTwo = eduardo.substring(eduardo.length()-2);
        String ultimateLetterThree = edward.substring(edward.length()-2);

        //------------------------------------------------------------------------------
        
        String result = upperCaseLetter.concat("." + ultimateLetter);
        System.out.println("result = " + result);

        String resultTwo = upperCaseLetterTwo.concat("." + ultimateLetterTwo);
        System.out.println("result = " + resultTwo);

        String resultThree = upperCaseLetterThree.concat("." + ultimateLetterThree);
        System.out.println("result = " + resultThree);








    }
}
