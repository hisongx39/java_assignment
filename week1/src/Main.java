//온도 변환(섭씨<->화씨) 프로그램
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Hello!");
        
        while(true) {
            System.out.print("Please choose a source unit (C, F) or type 'exit' to quit: ");
            String str = in.next();

            if (str.equalsIgnoreCase("c")) {
                System.out.print("Enter the temperature in Celsius: ");
                double tem = in.nextDouble();

                double result = celsiusToFahrenheit(tem);
                System.out.println(tem+" Celsius is "+result+" Fahrenheit.\n");

            } else if(str.equalsIgnoreCase("F")) {
                System.out.print("Enter the temperature in Fahrenheit: ");
                double tem = in.nextDouble();

                double result = fahrenheitToCelsius(tem);
                System.out.println(tem+" Fahrenheit is "+result+" Celsius.\n");

            } else if(str.equalsIgnoreCase("exit")){
                System.out.print("Good bye!");
                break;
            }
            else{
                System.out.println("Invalid input.\n");
            }
        }
        in.close();

    }

    public static double celsiusToFahrenheit(double celsius){
        double f = (celsius*1.8)+32;
        return f;
    }

    public static double fahrenheitToCelsius(double fahrenheit){
        double c = (fahrenheit-32)/1.8;
        return c;
    }
}