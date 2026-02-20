# 💱 Conversor de Moedas - Challenge Alura & ONE

Este é um projeto de conclusão do Desafio de Programação do programa **Oracle Next Education (ONE)** em parceria com a **Alura**. O objetivo é desenvolver um conversor de moedas que utilize uma API externa para obter taxas de câmbio em tempo real.

## 🚀 Funcionalidades
* Interface via console interativa.
* Obtenção de taxas de câmbio em tempo real através da ExchangeRate-API.
* Suporte para conversão entre 6 tipos de moedas:
  * Dólar (USD), Real (BRL), Euro (EUR), Peso Argentino (ARS), etc.
* Tratamento de erros para garantir o funcionamento contínuo do programa.

## 🛠️ Tecnologias Utilizadas
* **Java 17** (LTS)
* **Gson 2.11.0** (Para manipulação de JSON)
* **HttpClient/HttpRequest** (Para requisições à API)
* **ExchangeRate-API** (Fonte dos dados de câmbio)

## 💻 Exemplo de Funcionamento
Abaixo, uma simulação de como o programa interage no terminal:
```text
***************************************************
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
1
Digite o valor que deseja converter:
100
O valor 100,00 [USD] corresponde ao valor final de =>>> 525,79 [BRL]
```
## 📋 Como rodar o projeto
1. Clone este repositório.
2. Certifique-se de ter o **Java 17** instalado.
3. Importe a biblioteca **Gson** na pasta `lib`.
4. Obtenha sua chave gratuita em [ExchangeRate-API](https://www.exchangerate-api.com/).
5. No arquivo `Main.java`, substitua a variável `apiKey` pela sua chave pessoal.
6. Execute a classe `Main`.
7. **Nota de uso:** O programa utiliza o padrão internacional para valores decimais. Portanto, utilize o **ponto (.)** como separador (ex: `100.50`) em vez de vírgula.