import java.util.Scanner;
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("Choose your party affiliation (D-Democrat, R-Republican, or I-Independent)");
            String party = scanner.next();

            if ("D".equalsIgnoreCase(party)) {
                System.out.println("You get donkey");}
            else if ("R".equalsIgnoreCase(party)) {
                System.out.println("You get elephant");}
            else if ("I".equalsIgnoreCase(party)) {
                System.out.println("You get a independent person");}
            else {
                System.out.println("You chose other party");}
        }
    }
