import java.util.Scanner;

public class VerificadorInfracao {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite a velocidade máxima permitida na via (km/h): ");
        double velocidadePermitida = scanner.nextDouble();

        System.out.print("Digite a velocidade registrada do veículo (km/h): ");
        double velocidadeRegistrada = scanner.nextDouble();

        double limiteInfracaoMedia = velocidadePermitida * 1.20;

        if (velocidadeRegistrada <= velocidadePermitida) {
            System.out.println("Sem Infração: O veículo está dentro do limite permitido.");
        } else if (velocidadeRegistrada <= limiteInfracaoMedia) {
            System.out.println("Infração Média: O veículo ultrapassou o limite, mas em até 20%.");
        } else {
            System.out.println("Infração Grave: O veículo ultrapassou o limite em mais de 20%.");
        }

        scanner.close();
    }
}