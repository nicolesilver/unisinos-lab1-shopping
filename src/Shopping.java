public class Shopping {
    private String nome;
    private Endereco endereco;
    private Loja[] lojas;

    public Shopping(String nome, Endereco endereco, int maxLojas) {
        this.nome = nome;
        this.endereco = endereco;
        this.lojas = new Loja[maxLojas];
    }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public Endereco getEndereco() { return endereco; }
    public void setEndereco(Endereco endereco) { this.endereco = endereco; }
    public Loja[] getLojas() { return lojas; }
    public void setLojas(Loja[] lojas) { this.lojas = lojas; }

    public boolean insereLoja(Loja loja) {
        for (int i = 0; i < lojas.length; i++) {
            if (lojas[i] == null) {
                lojas[i] = loja;
                return true;
            }
        }
        return false;
    }

    public boolean removeLoja(String nome) {
        for (int i = 0; i < lojas.length; i++) {
            if (lojas[i] != null && lojas[i].getNome().equals(nome)) {
                lojas[i] = null;
                return true;
            }
        }
        return false;
    }

    public int quantidadeLojasPorTipo(String tipo) {
        int quantidade = 0;

        for (int i = 0; i < lojas.length; i++) {
            if (lojas[i] == null) continue;

            if (tipo.equals("Cosmético") && lojas[i] instanceof Cosmetico) quantidade++;
            else if (tipo.equals("Vestuário") && lojas[i] instanceof Vestuario) quantidade++;
            else if (tipo.equals("Bijuteria") && lojas[i] instanceof Bijuteria) quantidade++;
            else if (tipo.equals("Alimentação") && lojas[i] instanceof Alimentacao) quantidade++;
            else if (tipo.equals("Informática") && lojas[i] instanceof Informatica) quantidade++;
        }

        if (!tipo.equals("Cosmético") && !tipo.equals("Vestuário") &&
                !tipo.equals("Bijuteria") && !tipo.equals("Alimentação") &&
                !tipo.equals("Informática")) {
            return -1;
        }

        return quantidade;
    }

    public Informatica lojaSeguroMaisCaro() {
        Informatica maisCara = null;
        for (int i = 0; i < lojas.length; i++) {
            if (lojas[i] instanceof Informatica) {
                Informatica inf = (Informatica) lojas[i];
                if (maisCara == null || inf.getSeguroEletronicos() > maisCara.getSeguroEletronicos()) {
                    maisCara = inf;
                }
            }
        }
        return maisCara;
    }

    @Override
    public String toString() {
        return "Shopping: " + nome +
                "\nEndereço: " + endereco +
                "\nCapacidade de lojas: " + lojas.length;
    }
}