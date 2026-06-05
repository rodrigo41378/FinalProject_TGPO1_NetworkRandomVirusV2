import java.util.ArrayList;

public class Rede {

    private ArrayList<ArrayList<Integer>> conexoes;

    private String[] nomes;

    private int servidor;

    private int bancoDados;

    private int pcInicial;

    public Rede(int total) {

        conexoes = new ArrayList<>();

        nomes = new String[total];

        for (int i = 0; i < total; i++) {
            conexoes.add(new ArrayList<>());
        }
    }

    public void setNome(int pos, String nome) {
        nomes[pos] = nome;
    }

    public String getNome(int pos) {
        return nomes[pos];
    }

    public void addConexao(int origem, int destino) {
        conexoes.get(origem).add(destino);
        conexoes.get(destino).add(origem);
    }

    public void mostrarGrafo() {
        System.out.println("\nGrafo");
        for (int i = 0; i < conexoes.size(); i++) {
            System.out.print(nomes[i] + " > ");
            for (int ligado : conexoes.get(i)) {
                System.out.print(nomes[ligado] + " | ");
            }
            System.out.println();
        }
    }

    public boolean temCiclo() {

        boolean[] visitados = new boolean[getTotalVertices()];

        for (int i = 0; i < getTotalVertices(); i++) {
            if (!visitados[i]) {
                if (dfsCiclo(i, visitados, -1)) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean dfsCiclo(int atual, boolean[] visitados, int pai) {

        visitados[atual] = true;

        for (int prox : conexoes.get(atual)) {
            if (!visitados[prox]) {
                if (dfsCiclo(prox, visitados, atual)) {
                    return true;
                }
            } else if (prox != pai) {
                return true;
            }
        }
        return false;
    }

    public ArrayList<ArrayList<Integer>> getConexoes() {
        return conexoes;
    }

    public int getTotalVertices() {
        return conexoes.size();
    }

    public int getServidor() {
        return servidor;
    }

    public void setServidor(int servidor) {
        this.servidor = servidor;
    }

    public int getBancoDados() {
        return bancoDados;
    }

    public void setBancoDados(int bancoDados) {
        this.bancoDados = bancoDados;
    }

    public int getPcInicial() {
        return pcInicial;
    }

    public void setPcInicial(int pcInicial) {
        this.pcInicial = pcInicial;
    }
}