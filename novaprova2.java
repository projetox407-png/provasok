import java.util.Scanner; // Importa a classe Scanner para ler dados do usuário

public class novaprova2 {

    public static void main(String[] args) {

// 1. Configura o Scanner para leitura de dados
        Scanner scanner = new Scanner(System.in);

// 2. Solicita a temperatura em Celsius
        System.out.println("--- Conversor de Temperaturas ---");
        System.out.print("Digite a temperatura em Celsius (°C): ");

// 3. Lê o valor em Celsius (usando double para aceitar decimais)
        double celsius = scanner.nextDouble();

// 4. Fecha o Scanner (boa prática)
        scanner.close();

// 5. Calcula a temperatura em Fahrenheit
// Fórmula: Fahrenheit (°F) = (Celsius (°C) * 9/5) + 32
// Nota: 9.0/5.0 garante que o cálculo seja feito com ponto flutuante (decimal)
        double fahrenheit = (celsius * (9.0 / 5.0)) + 32;

// 6. Calcula a temperatura em Kelvin
// Fórmula: Kelvin (K) = Celsius (°C) + 273.15
        double kelvin = celsius + 273.15;

// 7. Exibe os resultados na tela (de forma clara e informativa)
        System.out.println("\n--- Resultados da Conversão ---");

// Usamos String.format para garantir que os valores sejam exibidos com uma casa decimal, como no exemplo.
        System.out.println("Temperatura em Celsius: " + String.format("%.1f", celsius) + " °C");
        System.out.println("Temperatura em Fahrenheit: " + String.format("%.1f", fahrenheit) + " °F");
        System.out.println("Temperatura em Kelvin: " + String.format("%.2f", kelvin) + " K");

        System.out.println("---------------------------------");
    }
}
