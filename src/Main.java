import com.google.gson.Gson;
import java.util.Scanner;
import java.util.Locale;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.InputMismatchException;

public class Main {
    public static void main(String[] args) {
        String apiKey = "COLE SUA CHAVE AQUI!";
        // Configura o Scanner para aceitar o ponto como separador decimal (ex: 10.50)
        Scanner leitura = new Scanner(System.in).useLocale(Locale.US);
        HttpClient client = HttpClient.newHttpClient();
        Gson gson = new Gson();

        int opcao = 0;

        String menu = """
                \n***************************************************
                Seja bem-vindo(a) ao Conversor de Moeda!
                
                1) Dólar (USD) => Real (BRL)
                2) Real (BRL) => Dólar (USD)
                3) Euro (EUR) => Real (BRL)
                4) Real (BRL) => Euro (EUR)
                5) Dólar (USD) => Peso Argentino (ARS)
                6) Peso Argentino (ARS) => Dólar (USD)
                7) Sair
                Escolha uma opção válida:
                ***************************************************
                """;

        while (opcao != 7) {
            System.out.println(menu);

            try {
                opcao = leitura.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Erro: Por favor, digite apenas números inteiros para escolher a opção.");
                leitura.nextLine();
                opcao = 0;
                continue;
            }

            if (opcao == 7) {
                System.out.println("Saindo do programa... Até logo!");
                break;
            }

            String base = "";
            String alvo = "";

            // Configura as moedas baseada na escolha do menu
            switch (opcao) {
                case 1 -> { base = "USD"; alvo = "BRL"; }
                case 2 -> { base = "BRL"; alvo = "USD"; }
                case 3 -> { base = "EUR"; alvo = "BRL"; }
                case 4 -> { base = "BRL"; alvo = "EUR"; }
                case 5 -> { base = "USD"; alvo = "ARS"; }
                case 6 -> { base = "ARS"; alvo = "USD"; }
                default -> {
                    System.out.println("Opção inválida! Tente novamente.");
                    continue;
                }
            }

            System.out.println("Digite o valor que deseja converter:");

            try {
                double valorParaConverter = leitura.nextDouble();

                // Monta a URL dinamicamente com as moedas escolhidas
                String endereco = "https://v6.exchangerate-api.com/v6/" + apiKey + "/pair/" + base + "/" + alvo;

                HttpRequest request = HttpRequest.newBuilder()
                        .uri(URI.create(endereco))
                        .build();

                HttpResponse<String> response = client
                        .send(request, HttpResponse.BodyHandlers.ofString());

                Moeda minhaMoeda = gson.fromJson(response.body(), Moeda.class);

                // Faz o cálculo final
                double valorConvertido = valorParaConverter * minhaMoeda.conversion_rate();

                System.out.printf(Locale.US, "O valor %.2f [%s] corresponde ao valor final de =>>> %.2f [%s]%n",
                        valorParaConverter, base, valorConvertido, alvo);

            } catch (InputMismatchException e) {
                System.out.println("Erro: O valor da moeda deve ser numérico (Ex: 100.50).");
                leitura.nextLine(); // Limpa o buffer
            } catch (Exception e) {
                System.out.println("Erro ao realizar a conversão: " + e.getMessage());
            }
        }
        leitura.close();
    }
}