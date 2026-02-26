public class ListaSimples implements ListaOperacoes {

    private final String[] elementos;
    private int tamanho;

    public ListaSimples(int capacidade) {
        this.elementos = new String[capacidade];
        this.tamanho = 0;
    }

    public void exibir() {
        System.out.print("[");
        for (int i = 0; i < tamanho; i++) {
            System.out.print(elementos[i]);
            if (i < tamanho - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }

    public boolean adicionarElemento(String elemento) {
        if (tamanho == elementos.length) {
            return false;
        }
        elementos[tamanho] = elemento;
        tamanho++;
        return true;
    }

    public boolean removerElemento(String elemento) {
        for (int i = 0; i < tamanho; i++) {
            if (elementos[i] != null && elementos[i].equals(elemento)) {
                for (int j = i; j < tamanho - 1; j++) {
                    elementos[j] = elementos[j + 1];
                }
                elementos[tamanho - 1] = null;
                tamanho--;
                return true;
            }
        }
        return false;
    }

    @Override
    public int removerTodas(String elemento) {
        int removidos = 0;
        for (int i = 0; i < tamanho; i++) {
            if (elementos[i] != null && elementos[i].equals(elemento)) {
                for (int j = i; j < tamanho - 1; j++) {
                    elementos[j] = elementos[j + 1];
                }
                elementos[tamanho - 1] = null;
                tamanho--;
                removidos++;
                i--;
            }
        }
        return removidos;
    }

    @Override
    public int contar() {
        return tamanho;
    }

    @Override
    public int adicionarVarios(String[] novos) {
        int adicionados = 0;
        for (int i = 0; i < novos.length && tamanho < elementos.length; i++) {
            elementos[tamanho] = novos[i];
            tamanho++;
            adicionados++;
        }
        return adicionados;
    }

    @Override
    public String obter(int indice) {
        if (indice < 0 || indice >= tamanho) {
            return null;
        }
        return elementos[indice];
    }

    @Override
    public boolean inserir(int indice, String elemento) {
        if (indice < 0 || indice > tamanho) {
            return false;
        }
        if (tamanho == elementos.length) {
            return false;
        }
        for (int i = tamanho; i > indice; i--) {
            elementos[i] = elementos[i - 1];
        }
        elementos[indice] = elemento;
        tamanho++;
        return true;
    }

    @Override
    public String removerPorIndice(int indice) {
        if (indice < 0 || indice >= tamanho) {
            return null;
        }
        String removido = elementos[indice];
        for (int i = indice; i < tamanho - 1; i++) {
            elementos[i] = elementos[i + 1];
        }
        elementos[tamanho - 1] = null;
        tamanho--;
        return removido;
    }

    @Override
    public void limpar() {
        for (int i = 0; i < tamanho; i++) {
            elementos[i] = null;
        }
        tamanho = 0;
    }

    @Override
    public int ultimoIndiceDe(String elemento) {
        for (int i = tamanho - 1; i >= 0; i--) {
            if (elementos[i] != null && elementos[i].equals(elemento)) {
                return i;
            }
        }
        return -1;
    }

    @Override
    public int contarOcorrencias(String elemento) {
        int cont = 0;
        for (int i = 0; i < tamanho; i++) {
            if (elementos[i] != null && elementos[i].equals(elemento)) {
                cont++;
            }
        }
        return cont;
    }

    @Override
    public int substituir(String antigo, String novo) {
        int substituicoes = 0;
        for (int i = 0; i < tamanho; i++) {
            if (elementos[i] != null && elementos[i].equals(antigo)) {
                elementos[i] = novo;
                substituicoes++;
            }
        }
        return substituicoes;
    }
}
