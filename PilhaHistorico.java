package AV3;
public class PilhaHistorico {
    private Node topo;

    public void empilhar(Paciente p) {
        Node novo = new Node(p);
        novo.proximo = topo;
        topo = novo;
    }

    public Paciente desempilhar() {
        if (topo == null) return null;
        Paciente p = topo.paciente;
        topo = topo.proximo;
        return p;
    }

    public void exibirHistorico() {
        System.out.println("\n--- HISTÓRICO DE ATENDIDOS ---");
        if (topo == null) {
            System.out.println("Nenhum paciente atendido ainda.");
            return;
        }

        Node aux = topo;
        while (aux != null) {
            System.out.println(aux.paciente);
            aux = aux.proximo;
        }
    }
}
