package AV3;
public class Node {
    Paciente paciente;
    Node proximo;

    public Node(Paciente p) {
        this.paciente = p;
        this.proximo = null;
    }
}
