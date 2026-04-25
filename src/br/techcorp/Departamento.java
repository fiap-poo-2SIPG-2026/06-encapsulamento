package br.techcorp;

public class Departamento {

    private String codigo;
    private String nome;
    private Funcionario[] funcionarios;
    private int totalFuncionarios;

    public Departamento(String codigo, String nome, int capacidade) {
        this.codigo = codigo;
        this.nome = nome;
        this.funcionarios = new Funcionario[capacidade];
        this.totalFuncionarios = 0;
    }

    // métodos de negócio ─────────────────────────────────────────────────────
    public void adicionarFuncionario(Funcionario f) {
        if (f == null || !f.isAtivo()) {
            return;
        }
        if (totalFuncionarios >= funcionarios.length) {
            return;
        }
        funcionarios[totalFuncionarios] = f;
        totalFuncionarios++;
    }

    public void removerFuncionario(String matricula) {
        int indice = buscarIndice(matricula);
        if (indice == -1) {
            System.out.println("Funcionário com matrícula " + matricula + " não encontrado.");
            return;
        }
        funcionarios[indice].desligar();
        for (int i = indice; i < totalFuncionarios - 1; i++) {
            funcionarios[i] = funcionarios[i + 1];
        }
        funcionarios[totalFuncionarios - 1] = null;
        totalFuncionarios--;
    }

    public double calcularFolhaTotalLiquida() {
        double total = 0;
        for (int i = 0; i < totalFuncionarios; i++) {
            if (funcionarios[i] != null && funcionarios[i].isAtivo()) {
                total += funcionarios[i].calcularSalarioLiquido();
            }
        }
        return total;
    }

    public int getTotalFuncionariosAtivos() {
        int count = 0;
        for (int i = 0; i < totalFuncionarios; i++) {
            if (funcionarios[i] != null && funcionarios[i].isAtivo()) {
                count++;
            }
        }
        return count;
    }

    public Funcionario buscarFuncionario(String matricula) {
        int indice = buscarIndice(matricula);
        return indice != -1 ? funcionarios[indice] : null;
    }

    public void exibirRelatorio() {
        System.out.println("========================================");
        System.out.println("Departamento : " + nome + " (Cód: " + codigo + ")");
        System.out.println("Funcionários ativos : " + getTotalFuncionariosAtivos());
        System.out.println("Folha líquida total : R$ " + String.format("%.2f", calcularFolhaTotalLiquida()));
        System.out.println("========================================");
    }

    // auxiliar privado ───────────────────────────────────────────────────────
    private int buscarIndice(String matricula) {
        for (int i = 0; i < totalFuncionarios; i++) {
            if (funcionarios[i] != null && funcionarios[i].getMatricula().equals(matricula)) {
                return i;
            }
        }
        return -1;
    }

    // getters e setters ──────────────────────────────────────────────────────
    public String getCodigo() {
        return codigo;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
}