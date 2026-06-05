import javax.swing.*;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class SimulacaoVirus {

    // BFS
    public int executarBFS(Rede network,JTextArea area) {

        long inicioTempo = System.nanoTime();

        boolean[] infectados = new boolean[network.getTotalVertices()];

        Queue<Integer> fila = new LinkedList<>();

        int inicio = network.getPcInicial();

        infectados[inicio] = true;

        fila.add(inicio);

        int passos = 0;

        int totalInfectados = 1;

        int passoServidor = -1;

        int passoBanco = -1;

        area.append("\nPropagação\n");

        area.append("\nVírus iniciou em " + network.getNome(inicio) + "\n");

        while (!fila.isEmpty()) {
            int tamFila = fila.size();
            passos++;

            area.append("\n----- Passo " + passos + " -----\n");

            for (int i = 0; i < tamFila; i++) {

                int atual = fila.poll();

                ArrayList<Integer> ligados = network.getConexoes().get(atual);

                for (int prox : ligados) {
                    if (!infectados[prox]) {
                        infectados[prox] = true;
                        fila.add(prox);
                        totalInfectados++;

                        area.append(network.getNome(atual) + " infectou " + network.getNome(prox) + "\n");

                        // Servidor
                        if (prox == network.getServidor()) {
                            passoServidor = passos;
                            area.append("\n>>> Servidor infectado <<<\n");
                        }

                        // Banco
                        if (prox == network.getBancoDados()) {
                            passoBanco = passos;
                            area.append("\n>>> Banco de dados infectado <<<\n");
                        }
                    }
                }
            }
        }

        long fimTempo = System.nanoTime();

        long tempoTotal = fimTempo - inicioTempo;

        double tempoMs = tempoTotal / 1000000.0;

        area.append("\n----- Resultado -----\n");

        area.append("\nInfectados: " + totalInfectados + "\n");

        area.append("Passos: " + passos + "\n");

        area.append("Tempo BFS (ms): " + tempoMs + "\n");

        if (passoServidor != -1) {
            area.append("Servidor infectado no passo " + passoServidor + "\n");
        }

        if (passoBanco != -1) {
            area.append("Banco infectado no passo " + passoBanco + "\n");
        }
        return passos;
    }

    // DFS
    public void executarDFS(Rede network, int inicio, JTextArea area) {

        long inicioTempo = System.nanoTime();

        boolean[] visitados = new boolean[network.getTotalVertices()];

        area.append("\nAnálise DFS\n");

        area.append("\nOrdem visita:\n");

        dfs(network, inicio, visitados, area);

        long fimTempo =
                System.nanoTime();

        double tempoMs = (fimTempo - inicioTempo) / 1000000.0;

        area.append("\n\na DFS percorreu toda rede\n");

        area.append("Todos dispositivos conectados\n");

        area.append("Tempo DFS (ms): " + tempoMs + "\n");
    }

    // DFS recursivo
    private void dfs(Rede network, int atual, boolean[] visitados, JTextArea area) {
        visitados[atual] = true;
        area.append(">>> " + network.getNome(atual) + "\n");
        ArrayList<Integer> ligados = network.getConexoes().get(atual);
        for (int prox : ligados) {
            if (!visitados[prox]) {
                dfs(network, prox, visitados, area);
            }
        }
    }
}