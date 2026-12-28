
import java.util.Arrays;
import java.util.Random;

public class Bilhete {
    
    private int[] numerosEscolhidos;
    private static int[] resultadoSorteio;

    public Bilhete(int[] numerosEscolhidos) {
        this.numerosEscolhidos = numerosEscolhidos;
    }

    // Método para realizar o sorteio
    public static void realizarSorteio() {

        Random random = new Random();

        resultadoSorteio = new int[6];

        for(int i = 0; i < resultadoSorteio.length; i++) {

            int numero;

            numero = random.nextInt(60) + 1;
            resultadoSorteio[i] = numero;

            for(int j = 0; j < i; j++) {
                if(resultadoSorteio[j] == numero) {
                    i--;   
                    break;
                } 
            }

        }
    
        Arrays.sort(resultadoSorteio);
    }

    // Método para contar quantos números o(a) jogador(a) acertou
    public int contarAcertos() {

        int acertos = 0;

        for(int numeroEscolhido : numerosEscolhidos) {
            for(int numeroSorteado : resultadoSorteio) {
                if(numeroEscolhido == numeroSorteado) {
                    acertos++;
                }
            }
        }
        
        return acertos;

    }

    // Exibir os resultados
    public void exibirResultados() {
        System.out.println("Números escolhidos: " + Arrays.toString(numerosEscolhidos));
    
        int acertos = contarAcertos();

        if(acertos == 0) {
            System.out.println("Você não acertou nenhum número.");
        } else if (acertos == 1 ) {
            System.out.println("Você acertou 1 número!");
        } else {
            System.out.println("Você acertou " + acertos + " números!");
        }

        System.out.println("");
    }

    public static void exibirSorteio() {
        System.out.println("Números sorteados: " + Arrays.toString(resultadoSorteio));
    }


}
