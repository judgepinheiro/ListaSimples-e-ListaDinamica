public class ListaDinamica implements ListaOperacoes {

    private static class No {
        String valor;
        No proximo;

        No(String valor) {
            this.valor = valor;
        }
    }

    private No inicio;
    private int tamanho;

    public ListaDinamica() {
        this.inicio = null;
        this.tamanho = 0;
    }

    public void exibir() {
        System.out.print("[");
        No atual = inicio;
        while (atual != null) {
            System.out.print(atual.valor);
            if (atual.proximo != null) {
                System.out.print(", ");
            }
            atual = atual.proximo;
        }
        System.out.println("]");
    }

    public boolean adicionarElemento(String elemento) {
        No novo = new No(elemento);
        if (inicio == null) {
            inicio = novo;
        } else {
            No atual = inicio;
            while (atual.proximo != null) {
                atual = atual.proximo;
            }
            atual.proximo = novo;
        }
        tamanho++;
        return true;
    }

    public boolean removerElemento(String elemento) {
        if (inicio == null) {
            return false;
        }

        if (inicio.valor.equals(elemento)) {
            inicio = inicio.proximo;
            tamanho--;
            return true;
        }

        No anterior = inicio;
        No atual = inicio.proximo;

        while (atual != null) {
            if (atual.valor.equals(elemento)) {
                anterior.proximo = atual.proximo;
                tamanho--;
                return true;
            }
            anterior = atual;
            atual = atual.proximo;
        }

        return false;
    }

    @Override
    public int removerTodas(String elemento) {
        int removidos = 0;

        while (inicio != null && inicio.valor.equals(elemento)) {
            inicio = inicio.proximo;
            tamanho--;
            removidos++;
        }

        No atual = inicio;
        No anterior = null;

        while (atual != null) {
            if (atual.valor.equals(elemento)) {
                anterior.proximo = atual.proximo;
                tamanho--;
                removidos++;
                atual = anterior.proximo;
            } else {
                anterior = atual;
                atual = atual.proximo;
            }
        }

        return removidos;
    }

    @Override
    public int contar() {
        return tamanho;
    }

    @Override
    public int adicionarVarios(String[] elementos) {
        int adicionados = 0;
        for (String e : elementos) {
            adicionarElemento(e);
            adicionados++;
        }
        return adicionados;
    }

    @Override
    public String obter(int indice) {
        if (indice < 0 || indice >= tamanho) {
            return null;
        }
        No atual = inicio;
        int i = 0;
        while (i < indice) {
            atual = atual.proximo;
            i++;
        }
        return atual.valor;
    }

    @Override
    public boolean inserir(int indice, String elemento) {
        if (indice < 0 || indice > tamanho) {
            return false;
        }

        No novo = new No(elemento);

        if (indice == 0) {
            novo.proximo = inicio;
            inicio = novo;
        } else {
            No anterior = inicio;
            for (int i = 0; i < indice - 1; i++) {
                anterior = anterior.proximo;
            }
            novo.proximo = anterior.proximo;
            anterior.proximo = novo;
        }

        tamanho++;
        return true;
    }

    @Override
    public String removerPorIndice(int indice) {
        if (indice < 0 || indice >= tamanho || inicio == null) {
            return null;
        }

        String removido;

        if (indice == 0) {
            removido = inicio.valor;
            inicio = inicio.proximo;
        } else {
            No anterior = inicio;
            for (int i = 0; i < indice - 1; i++) {
                anterior = anterior.proximo;
            }
            No alvo = anterior.proximo;
            removido = alvo.valor;
            anterior.proximo = alvo.proximo;
        }

        tamanho--;
        return removido;
    }

    @Override
    public void limpar() {
        inicio = null;
        tamanho = 0;
    }

    @Override
    public int ultimoIndiceDe(String elemento) {
        int indice = -1;
        int pos = 0;
        No atual = inicio;

        while (atual != null) {
            if (atual.valor.equals(elemento)) {
                indice = pos;
            }
            atual = atual.proximo;
            pos++;
        }

        return indice;
    }

    @Override
    public int contarOcorrencias(String elemento) {
        int cont = 0;
        No atual = inicio;

        while (atual != null) {
            if (atual.valor.equals(elemento)) {
                cont++;
            }
            atual = atual.proximo;
        }

        return cont;
    }

    @Override
    public int substituir(String antigo, String novo) {
        int substituicoes = 0;
        No atual = inicio;

        while (atual != null) {
            if (atual.valor.equals(antigo)) {
                atual.valor = novo;
                substituicoes++;
            }
            atual = atual.proximo;
        }

        return substituicoes;
    }
}
