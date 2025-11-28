package AV3;

public class FilaPrioridade {
    private Node inicio;
    
    public void adicionar(Paciente p) {
        Node novo = new Node(p);

        if (inicio == null || p.getPrioridade() < inicio.paciente.getPrioridade()) {
            novo.proximo = inicio;
            inicio = novo;
        } else {
            Node atual = inicio;
            while (atual.proximo != null &&
                    atual.proximo.paciente.getPrioridade() <= p.getPrioridade()) {
                atual = atual.proximo;
            }
            novo.proximo = atual.proximo;
            atual.proximo = novo;
        }
    }

    public Paciente chamarProximo() {
        if (inicio == null) return null;
        
        Paciente p = inicio.paciente;
        inicio = inicio.proximo;
        
        return p;
    }

    public void exibirFila() {
        System.out.println("\n--- PACIENTES NA FILA ---");
        if (inicio == null) {
            System.out.println("Fila vazia.");
            return;
        }

        Node aux = inicio;
        
        while (aux != null) {
            System.out.println(aux.paciente);
            aux = aux.proximo;
        }
    }
}

