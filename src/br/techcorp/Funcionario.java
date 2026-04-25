package br.techcorp;

public class Funcionario {

    private String matricula;
    private String nome;
    private String cargo;
    private double salarioBase;
    private double percentualBonus;
    private boolean ativo;

    public Funcionario(String matricula, String nome, String cargo, double salarioBase) {
        this.matricula = matricula;
        this.nome = nome;
        this.cargo = cargo;
        this.salarioBase = salarioBase;
        this.percentualBonus = 0.0;
        this.ativo = true;
    }

    // métodos de negócio ─────────────────────────────────────────────────────

    public double calcularSalarioLiquido() {
        double bonus = salarioBase * (percentualBonus / 100.0);
        double bruto = salarioBase + bonus;
        double imposto = bruto * 0.15;
        return bruto - imposto;
    }

    public void aplicarAumento(double percentual) {
        if (percentual <= 0 || percentual > 30) {
            return;
        }
        salarioBase = salarioBase * (1 + percentual / 100.0);
    }

    public void definirBonus(double percentual) {
        if (percentual < 0) {
            return;
        }
        this.percentualBonus = percentual;
    }

    public void desligar() {
        this.ativo = false;
        this.percentualBonus = 0.0;
    }

    public void exibirResumo() {
        System.out.println("Matrícula    : " + matricula);
        System.out.println("Nome         : " + nome);
        System.out.println("Cargo        : " + cargo);
        System.out.println("Salário Líq. : R$ " + String.format("%.2f", calcularSalarioLiquido()));
    }

    // gets e sets ─────────────────────────────────────────────────────
    public String getMatricula() {
        return matricula;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public boolean isAtivo() {
        return ativo;
    }


}