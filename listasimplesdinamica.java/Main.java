public class Main {

    public static void main(String[] args) {
        System.out.println("Comparação entre Lista Simples e Lista Dinâmica");
        System.out.println("----------------------------------------------");
        System.out.println();

        executarCenarioDeTeste("Lista simples (vetor fixo)", new ListaSimples(10));
        System.out.println();
        executarCenarioDeTeste("Lista dinâmica (lista encadeada)", new ListaDinamica());
    }

    private static void executarCenarioDeTeste(String nomeEstrutura, ListaOperacoes lista) {
        System.out.println("== " + nomeEstrutura + " ==");

        String[] nomesIniciais = {"Ana", "Carlos", "Ana", "Pedro"};
        int adicionados = lista.adicionarVarios(nomesIniciais);
        System.out.println("Nomes adicionados na criação da lista: " + adicionados);
        exibirLista(lista);

        System.out.println("Total de nomes na lista agora: " + lista.contar());

        System.out.println("Nome guardado na posição 1: " + lista.obter(1));

        boolean inseriu = lista.inserir(2, "Maria");
        System.out.println("colocando 'Maria' na posição 2: " + inseriu);
        exibirLista(lista);

        int ultimaPosicaoAna = lista.ultimoIndiceDe("Ana");
        System.out.println("Última posição em que 'Ana' aparece: " + ultimaPosicaoAna);

        int quantidadeAna = lista.contarOcorrencias("Ana");
        System.out.println("Quantas vezes 'Ana' aparece: " + quantidadeAna);

        int substituicoes = lista.substituir("Ana", "Ricardo");
        System.out.println("Trocando 'Ana' por 'Ricardo': " + substituicoes + " vez(es)");
        exibirLista(lista);

        String removido = lista.removerPorIndice(1);
        System.out.println("Nome removido da posição 1: " + removido);
        exibirLista(lista);

        int removidos = lista.removerTodas("Ricardo");
        System.out.println("Removendo todas as vezes que aparece 'Ricardo': " + removidos);
        exibirLista(lista);

        lista.limpar();
        System.out.println("Lista depois de limpar: " + lista.contar() + " nome(s)");
        exibirLista(lista);
    }

    private static void exibirLista(ListaOperacoes lista) {
        if (lista instanceof ListaSimples) {
            ((ListaSimples) lista).exibir();
        } else if (lista instanceof ListaDinamica) {
            ((ListaDinamica) lista).exibir();
        } else {
            System.out.println("[tipo de lista não existe]");
        }
        System.out.println();
    }
}
