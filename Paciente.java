package AV3;

public class Paciente {
    private String nome;
    private int prioridade;
    private String procedimento; 
    public Paciente(String nome, int prioridade) {
        this.nome = nome;
        this.prioridade = prioridade;
        this.procedimento = null; 
    }

    public String getNome() {
        return nome;
    }

    public int getPrioridade() {
        return prioridade;
    }    
    public void setProcedimento(String procedimento) {
        this.procedimento = procedimento;
    }
    public String getEtiquetaManchester() {
        switch (prioridade) {
            case 1: return "VERMELHO (Emergência - 0 min)";
            case 2: return "LARANJA (Muito Urgente - 10 min)";
            case 3: return "AMARELO (Urgente - 50 min)";
            case 4: return "VERDE (Pouco Urgente - 120 min)";
            case 5: return "AZUL (Não Urgente - 240 min)";
            
            default: return "Desconhecido";
        }
    }

    @Override
    public String toString() {
        if (procedimento != null) {
            return String.format("%s | Classificação: %s | Procedimento: %s", 
                nome, getEtiquetaManchester(), procedimento);
        }
        return nome + " [" + getEtiquetaManchester() + "]";
    }
}