import java.util.Scanner;

public class notas {
    public static void main(String[] args) {
    double notas [] = new double [8];
    Scanner sc=new Scanner (System.in);
    System.out.println("fale a minha primeira nota");
    notas[0]=sc.nextDouble();
    System.out.println("fale a minha segunda nota");
    notas[1]=sc.nextDouble();
    System.out.println("fale a minha terceira nota");
    notas[2]=sc.nextDouble();
    System.out.println("fale a minha quarta nota");
    notas[3]=sc.nextDouble();
    System.out.println("fale a minha quinta nota");
    notas[4]=sc.nextDouble();
    System.out.println("fale a minha sexta nota");
    notas[5]=sc.nextDouble();
    System.out.println("fale a minha setima nota");
    notas[6]=sc.nextDouble();
    System.out.println("fale a minha oitava nota");
    notas[7]=sc.nextDouble();

   System.out.println("a media do primeiro bimestre e "+(notas[0]+notas[1])/2);
   System.out.println("a media do segundo bimestres e"+(notas[2]+notas[3])/2);
    System.out.println("a media do terceiro bimestre e "+(notas[4]+notas[5])/2);
   System.out.println("a media do quarto bimestres e"+(notas[6]+notas[7])/2);
    System.out.println("a media do primeiro semestre e "+(notas[0]+notas[1]+notas[2]+notas[3])/4);
   System.out.println("a media do segundo semestres e"+(notas[4]+notas[5]+notas[6]+notas[7])/4);
   }
}

   