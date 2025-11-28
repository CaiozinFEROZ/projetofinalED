package AV3;

public class FilaTriagem {
    private Node head; 
    public void adicionar(Paciente p) {
        Node novo = new Node(p);    
        if (head == null) {
            head = novo;
        } else {            
            Node aux = head;
            while (aux.proximo != null) {
                aux = aux.proximo;
            }           
            aux.proximo = novo;
        }
    }

    public Paciente callNext() {
        if (head == null) return null;

        Paciente p = head.paciente;
        head = head.proximo;      
        return p;
    }

    public boolean isEmpty() {
        return head == null;
    }

    public void show() {
        if (head == null) {
            System.out.println("Triagem vazia.");
            return;
        }
        Node aux = head;
        while (aux != null) {           
            System.out.println(aux.paciente.getNome() + " (Aguardando classificação)");
            aux = aux.proximo;
        }
    }
}