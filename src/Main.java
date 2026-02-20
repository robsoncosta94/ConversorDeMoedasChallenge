import com.google.gson.Gson;
import java.util.Scanner;
import java.util.Locale; // Importação necessária para o Locale
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.InputMismatchException; // Importação para tratar o erro de digitação

public class Main {
    public static void main(String[] args) {
        String apiKey = "357a1a6a0b97d708691225b6";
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
                leitura.nextLine(); // Limpa o valor incorreto do scanner
                opcao = 0; // Reseta a opção para continuar no loop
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


/* original
import com.google.gson.Gson;
import java.util.Scanner;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class Main {
    public static void main(String[] args) {
        String apiKey = "357a1a6a0b97d708691225b6"; // Coloque sua chave aqui "SUA_CHAVE_AQUI"
        Scanner leitura = new Scanner(System.in);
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
            opcao = leitura.nextInt();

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
            double valorParaConverter = leitura.nextDouble();

            try {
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

                System.out.printf("O valor %.2f [%s] corresponde ao valor final de =>>> %.2f [%s]%n",
                        valorParaConverter, base, valorConvertido, alvo);

            } catch (Exception e) {
                System.out.println("Erro ao realizar a conversão: " + e.getMessage());
            }
        }
        leitura.close();
    }
}
*/