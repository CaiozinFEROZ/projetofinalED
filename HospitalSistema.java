package AV3;

public class HospitalSistema {
    private FilaTriagem filaTriagem; 
    private FilaPrioridade filaAtendimento; 
    private PilhaHistorico historico; 

    public HospitalSistema() {
        this.filaTriagem = new FilaTriagem();
        this.filaAtendimento = new FilaPrioridade();
        this.historico = new PilhaHistorico();
    }
    public void chegarNaRecepcao(String nome) {      
        Paciente p = new Paciente(nome, 5); 
        filaTriagem.adicionar(p);
        System.out.println("Recepção: " + nome + " chegou e aguarda triagem.");
    }
    public void realizarTriagem(int prioridadeManchester) {
        Paciente p = filaTriagem.callNext();      
        if (p == null) {
            System.out.println("Ninguém na triagem para classificar.");
            return;
        }
        Paciente classificado = new Paciente(p.getNome(), prioridadeManchester);
        
        filaAtendimento.adicionar(classificado); 
        System.out.println("Triagem: " + classificado.getNome() + " classificado como " + classificado.getEtiquetaManchester());
    }
    public void realizarAtendimento(String procedimentoRealizado) {
        Paciente p = filaAtendimento.chamarProximo();
        if (p == null) {
            System.out.println("Nenhum paciente aguardando médico!");
            return;
        }          
        p.setProcedimento(procedimentoRealizado);
        
        System.out.println("Atendendo: " + p.getNome());
        System.out.println("Procedimento: " + procedimentoRealizado);      
        historico.empilhar(p); 
    }
    public void mostrarFilas() {
        System.out.println("\n=== STATUS DO HOSPITAL ===");
        System.out.print("Triagem (Aguardando Classificação): ");
        filaTriagem.show(); 
        System.out.println("Espera Médica (Ordenada por Manchester):");
        filaAtendimento.exibirFila();
        System.out.println("==========================\n");
    }   
    public void mostrarHistorico() {
        historico.exibirHistorico();
    }
}