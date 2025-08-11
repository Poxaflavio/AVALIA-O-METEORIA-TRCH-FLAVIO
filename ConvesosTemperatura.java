import java.util.Scanner;


public class ConvesosTemperatura {


public static void main(String  args[]) {
Scanner scanner = new Scanner(System.in);


System.out.println("Digite a temperatura em Celsius: ");
double celsius = scanner.nextDouble();


double fahrenheit = (celsius * 9/5) + 32;

double Kelvin = celsius+273.15;


System.out.println("Temperatura em Fahrenheit:" + fahrenheit);
System.out.println("Temperatura em Kelvin:"+ Kelvin);

scanner.close();
}
}