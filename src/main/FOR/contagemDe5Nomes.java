import java.util.ArrayList;
import java.util.Scanner;

public class contagemDe5Nomes {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> DadosDeNomes = new ArrayList<>();

        System.out.println("Digite o primeiro nome: ");
        String nome1 = scanner.nextLine();
        DadosDeNomes.add(nome1);

        System.out.println("Digite o segundo nome: ");
        String nome2 = scanner.nextLine();
        DadosDeNomes.add(nome2);

        System.out.println("Digite o terceiro nome: ");
        String nome3 = scanner.nextLine();
        DadosDeNomes.add(nome3);

        System.out.println("Digite o quarto nome: ");
        String nome4 = scanner.nextLine();
        DadosDeNomes.add(nome4);

        System.out.println("Digite o quinto nome: ");
        String nome5 = scanner.nextLine();
        DadosDeNomes.add(nome5);

String vencedorTemporario = DadosDeNomes.get(0);


        for (int i = 0; i < DadosDeNomes.size();  i++) {
           String atual = DadosDeNomes.get(i);
           if (atual.length() > vencedorTemporario.length()) {
               vencedorTemporario = atual;
           }

        }
        System.out.println("O maior nome é: " + vencedorTemporario);



        scanner.close();
    }
}