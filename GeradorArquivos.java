import java.io.FileWriter;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.ArrayList;

public class GeradorArquivos {
    public static void main(String[] args) throws IOException {
        for (int i = 1; i <= 15; i++) {
            int quantidade = i * 10000; // 10k, 20k, ..., 150k
            gerarArquivo(quantidade);
        }
    }

    private static void gerarArquivo(int quantidade) throws IOException {
        List<Integer> numeros = new ArrayList<>();
        for (int i = 1; i <= quantidade; i++) {
            numeros.add(i);
        }
        Collections.shuffle(numeros); //desordena

        String nomeArquivo = "input" + (quantidade / 1000) + "k.txt";
        FileWriter writer = new FileWriter(nomeArquivo);

        for (int num : numeros) {
            writer.write(num + "\n");
        }
        writer.close();

        System.out.println("Arquivo gerado: " + nomeArquivo);
    }
}
