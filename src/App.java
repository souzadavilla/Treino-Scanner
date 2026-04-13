
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
      Scanner scanner = new Scanner(System.in);
      System.out.println("Qual o seu setor:");
        String setor = scanner.nextLine();
        
      if (setor.equals("TI")){
        System.out.println("Você é do setor de Ti");
        } 
        else if (setor.equals("RH")){
            System.out.println("voce faz parte do setor de RH");
        }
        else if (setor.equals("ADM")){
            System.out.println("voce faz parte do setor de Administração");
        }
        else {
            System.out.println("Setor não encontrado");
        }
        scanner.close();

      }
}
