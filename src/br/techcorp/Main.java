package br.techcorp;

public class Main {
    public static void main(String[] args) {
        // criação dos funcionários ───────────────────────────────────────────
        Funcionario f1 = new Funcionario("F001", "Carlos Mendes", "Desenvolvedor", 5000.00);
        Funcionario f2 = new Funcionario("F002", "Beatriz Souza", "Analista",      8200.00);
        Funcionario f3 = new Funcionario("F003", "Rafael Lima",   "Gerente",       7800.00);
        Funcionario f4 = new Funcionario("F004", "Juliana Costa", "UX Designer",   9600.00);

        // criação do departamento ────────────────────────────────────────────
        Departamento depto = new Departamento("TI-01", "Tecnologia da Informação", 10);
        depto.adicionarFuncionario(f1);
        depto.adicionarFuncionario(f2);
        depto.adicionarFuncionario(f3);
        depto.adicionarFuncionario(f4);

        // operações salariais ────────────────────────────────────────────────
        f1.definirBonus(10);            // bônus de 10% para Carlos
        f3.aplicarAumento(20);          // aumento de 20% para Rafael
        f2.aplicarAumento(35);          // deve ser rejeitado (> 30%)
        f4.definirBonus(-5);            // deve ser rejeitado (negativo)

        // resumo  ─────────────────────────────────────────────────────────────
        System.out.println("\n===== RESUMO INDIVIDUAL DOS FUNCIONÁRIOS =====");
        System.out.println("\n--- Funcionário 1 ---");
        f1.exibirResumo();
        System.out.println("\n--- Funcionário 2 ---");
        f2.exibirResumo();
        System.out.println("\n--- Funcionário 3 ---");
        f3.exibirResumo();
        System.out.println("\n--- Funcionário 4 ---");
        f4.exibirResumo();

        // relatório do departamento ──────────────────────────────────────────

        System.out.println("\n===== RELATÓRIO DO DEPARTAMENTO (antes do desligamento) =====");
        depto.exibirRelatorio();

        // desligamento via departamento ──────────────────────────────────────
        System.out.println("\nDesligando Beatriz Souza (F002)...");
        depto.removerFuncionario("F002");
        System.out.println("Status de Beatriz após desligamento — ativo: " + f2.isAtivo());

        // busca de funcionário ───────────────────────────────────────────────
        System.out.println("\nBuscando F003...");
        Funcionario encontrado = depto.buscarFuncionario("F003");
        if (encontrado != null) {
            encontrado.exibirResumo();
        }

        System.out.println("\nBuscando matrícula inexistente F999...");
        Funcionario naoEncontrado = depto.buscarFuncionario("F999");
        System.out.println("Resultado: " + (naoEncontrado == null ? "não encontrado" : naoEncontrado.getNome()));

        // relatório final ────────────────────────────────────────────────────
        System.out.println("\n===== RELATÓRIO DO DEPARTAMENTO (após desligamento) =====");
        depto.exibirRelatorio();

        // tentativa de adicionar funcionário inativo ─────────────────────────
        System.out.println("Tentando adicionar Beatriz novamente (inativa)...");
        depto.adicionarFuncionario(f2);
    }
}