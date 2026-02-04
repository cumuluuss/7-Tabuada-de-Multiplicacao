import java.util.Scanner;
import java.util.Locale;

public class Main {
  public static void main(String[] args) {

     Scanner leitor = new Scanner(System.in).useLocale(Locale.US);
   
    
     System.out.println("Tabuada até aonde vc quer!" + "\n" );
     System.out.println("Digite um número: ");
     double numero = leitor.nextDouble();
     System.out.println("Digite o enésimo termo da operação: ");
     int enesimo = leitor.nextInt();

    for(int i = 0; i <= enesimo; i++){
      double resultado = numero * i;
     System.out.println(numero + " x " + i + " = " + resultado);
      
    }







    

    leitor.close();
  }
}