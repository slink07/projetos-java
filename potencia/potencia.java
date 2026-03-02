package potencia;
import java.util.Scanner;

class main{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Consumo de energia");

        System.out.println("Digite o preço do kwatt: ");
        double precoPotencia = sc.nextDouble();

        
        System.out.println("Quantos aparelhos serao conectados: ");
        int qntMaquinario = sc.nextInt();
        sc.nextLine();

        System.out.println("Entre com o nome do maquinario: ");
        String nomeMaquinario = sc.nextLine();

        System.out.println("Qual a potencia do aparelho (watts): ");
        int potenciaMaquinario = sc.nextInt();

        System.out.println("Informe quantas horas por dia o Maquinario fica ligado: ");
        double horasLigado = sc.nextDouble();

        System.out.println("Quantos dias ele foi usado: ");
        int diasLigado = sc.nextInt();

    
        double kwatt = potenciaMaquinario / 1000.0;

        double consumoMensal = kwatt*horasLigado*diasLigado;

        System.out.printf("O consumo mensal do maquinario %s é %.2f kwatt \n",nomeMaquinario,consumoMensal);

        double custoMensal = consumoMensal * precoPotencia;
        
        System.out.printf("O custo mensal do maquinario %s é %.2f",nomeMaquinario, custoMensal);


        sc.close();
    }
}
