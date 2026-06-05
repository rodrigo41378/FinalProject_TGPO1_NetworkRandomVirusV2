import javax.swing.*;
import java.awt.*;

public class TelaPrincipal extends JFrame {

    private JTextArea area;

    static final int total_pcs = 100;

    public TelaPrincipal() {

        setTitle("Simulador Vírus");

        setSize(1000, 700);

        setDefaultCloseOperation(EXIT_ON_CLOSE);

        setLocationRelativeTo(null);

        setLayout(new BorderLayout());

        JPanel painel = new JPanel();

        JButton estrela = new JButton("Rede Estrela");

        JButton malha = new JButton("Rede Malha");

        JButton hibrida = new JButton("Rede Hibrida");

        painel.add(estrela);

        painel.add(malha);

        painel.add(hibrida);

        area = new JTextArea();

        area.setEditable(false);

        JScrollPane scroll = new JScrollPane(area);

        add(painel, BorderLayout.NORTH);

        add(scroll, BorderLayout.CENTER);

        // estrela
        estrela.addActionListener(e -> {
            executarEstrela();
        });

        // malha
        malha.addActionListener(e -> {
            executarMalha();
        });

        // hibrida
        hibrida.addActionListener(e -> {
            executarHibrida();
        });
    }

    private void executarEstrela() {

        area.setText("");

        Rede network = new Rede(total_pcs + 4);

        CriarRede criar = new CriarRede();

        SimulacaoVirus simulacao = new SimulacaoVirus();

        AnaliseRede analise = new AnaliseRede();

        criar.redeEstrela(network, total_pcs);

        area.append("\nRede Estrela\n");

        int passos = simulacao.executarBFS(network, area);

        simulacao.executarDFS(network, network.getPcInicial(), area);

        boolean ciclo = network.temCiclo();

        analise.analisar(network, passos, ciclo, area);
    }

    private void executarMalha() {

        area.setText("");

        Rede network = new Rede(total_pcs + 4);

        CriarRede criar = new CriarRede();

        SimulacaoVirus simulacao = new SimulacaoVirus();

        AnaliseRede analise = new AnaliseRede();

        criar.redeMalha(network, total_pcs);

        area.append("\nRede Malha\n");

        int passos = simulacao.executarBFS(network, area);

        simulacao.executarDFS(network, network.getPcInicial(), area);

        boolean ciclo = network.temCiclo();

        analise.analisar(network, passos, ciclo, area);
    }

    private void executarHibrida() {

        area.setText("");

        area.append("\nRede Híbrida\n");

        // estrela
        Rede estrela = new Rede(total_pcs + 4);

        CriarRede criar = new CriarRede();

        SimulacaoVirus simulacao = new SimulacaoVirus();

        AnaliseRede analise = new AnaliseRede();

        criar.redeEstrela(estrela, total_pcs);

        area.append("\nEstrela\n");

        int passos1 = simulacao.executarBFS(estrela, area);

        simulacao.executarDFS(estrela, estrela.getPcInicial(), area);

        boolean ciclo1 = estrela.temCiclo();

        analise.analisar(estrela, passos1, ciclo1, area);

        area.append("\n\n============================\n");

        // malha
        Rede malha = new Rede(total_pcs + 4);

        criar.redeMalha(malha, total_pcs);

        area.append("\nMalha\n");

        int passos2 = simulacao.executarBFS(malha, area);

        simulacao.executarDFS(malha, malha.getPcInicial(), area);

        boolean ciclo2 = malha.temCiclo();

        analise.analisar(malha, passos2, ciclo2, area);
    }
}