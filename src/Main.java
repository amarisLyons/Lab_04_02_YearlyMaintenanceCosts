//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        //Declarations
        double spring;
        double summer;
        double fall;
        double winter;
        double total;

        System.out.println("Enter the yearly maintenance costs for the Spring.");
        System.out.println("$325");
        spring = 325;


        System.out.println("Enter the yearly maintenance costs for the Summer.");
        System.out.println("$740");
        summer = 740;


        System.out.println("Enter the yearly maintenance costs for the Fall.");
        System.out.println("$220");
        fall = 220;


        System.out.println("Enter the yearly maintenance costs for the Winter.");
        System.out.println("$400");
        winter = 400;

        total = spring + summer + fall + winter;

        System.out.println("The total maintenance cost for the year is $" + total + ".");


    }
}