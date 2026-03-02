/*Cadastro e resumo de chamados de manutenção
Você vai criar um programa de console que ajuda uma equipe a registrar chamados de manutenção e, no final, mostrar um resumo.
O que o usuário faz (entrada manual):
Informa quantos chamados quer registrar.
Para cada chamado, informa:
Identificador do equipamento (ex.: “MOTOR-01”, “ESTEIRA-02”)
Tipo de chamado (somente um destes: Preventiva, Corretiva, Inspeção)
Prioridade (somente um destes: Baixa, Média, Alta)
Duração do atendimento em minutos (número inteiro positivo)
Regras:
Se o tipo ou a prioridade forem diferentes das opções permitidas, o programa deve avisar que a entrada é inválida e pedir novamente apenas aquele campo.
Duração não pode ser zero nem negativa.
O identificador do equipamento não pode ser vazio.
O que o programa deve mostrar (saída): Ao final do cadastro, exibir:
Total de chamados registrados.
Quantos chamados foram de cada tipo (Preventiva, Corretiva, Inspeção).
Quantos chamados foram de cada prioridade (Baixa, Média, Alta).
A soma total de minutos de atendimento.
O tempo médio de atendimento (em minutos).
Saida:
    Qual foi o chamado com maior duração, mostrando: equipamento, tipo, prioridade e duração.

OBS: Seria interessante irmos call ou discutirmos sobre o desafio, sobre possíveis soluções e etc. Não precisa ser obrigatoriamente feito de forma individual e estão livres para pesquisar se precisarem, caso usem IA para ajudar no raciocínio não terá problemas.

Tentar fazer em Java; */

import java.util.Scanner;

public class desafio_mensal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcao,chamado,prioridade,duracaoAtendimento;
        String maquina;
        System.out.println("Digite a opção para prosseguir (1-adicionar chamado novo, 2- Sair do programa): ");
        opcao = sc.nextInt();
        do {
            if(opcao == 2){
                System.out.println("Finalizando o sistema...");
                break;
            }
            System.out.println("Digite a maquina que vc vai adicionar: ");
            maquina = sc.nextLine();
            System.out.println("Digite o tipo de chamado que vc deseja: (1- Preventiva, 2- Corretiva, 3- Inspeção): ");
            chamado = sc.nextInt();
            System.out.println("Digite a prioridade desse chamado: (1-Baixa, 2-Média, 3-Alta): ");
            prioridade = sc.nextInt();
            System.out.println("Digite a duração desse atendimento em horas: ");
            duracaoAtendimento = sc.nextInt();
            
        } while (opcao == 1);
        
    }
}