/**
 * Loteria
 */

//import java.util.Arrays;
import java.util.Scanner;
import java.util.ArrayList;


public class SimuladorLoteria {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        ArrayList<Bilhete> bilhetes = new ArrayList<>();
    
        // Solicitando bilhetes do usuário
        while (true) {
            System.out.println("Digite 6 números para seu bilhete(entre 1 e 60): ");

            int[] numerosEscolhidos = new int[6];

            //Usuário(a) escolhe os números
            for(int i = 0; i < numerosEscolhidos.length; i++) {
                System.out.println("Digite o " + (i + 1) +  "° número: ");
                int escolha = sc.nextInt();

                if(escolha < 1 || escolha > 60) {
                    System.out.println("Número inválido!");
                    i--;
                    continue;
                }

                numerosEscolhidos[i] = escolha;

                for(int j = 0; j < i; j++) {
                    if(numerosEscolhidos[j] == escolha) {
                        System.out.println("Você já escolheu esse número.");
                        i--;
                        break;
                    }
                }
            }

            // Criando o bilhete com os números escolhidos
            Bilhete bilhete = new Bilhete(numerosEscolhidos);

            bilhetes.add(bilhete);

            // Pergunta se deseja continuar
            System.out.println("Deseja registrar outro bilhete?('s' ou 'n')");
            
            String resposta = sc.next();

            if(resposta.equals("n")) {
                break;
            } else {

            }
        }
    
        // Realizar o sorteio para cada bilhete
        System.out.println("Realizando o sorteio...");
        
        for(Bilhete bilhete : bilhetes) {
            bilhete.realizarSorteio();
            bilhete.exibirResultados();
        }
    
        sc.close();
    }
}