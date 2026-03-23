package view;

import model.Camisa;
import model.CamisaDAO;
import controller.JogoController;

import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.util.List;
import java.util.Random;

@SuppressWarnings("serial")

public class TelaJogo extends JFrame {

    private JTextArea areaJogador;
    private JTextArea areaMaquina;
    private JLabel resultado;
    private JButton btnJogar;

    private List<Camisa> cartas;

    public TelaJogo() {
        setTitle("Super Trunfo Flamengo");
        setSize(800, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(new Color(30, 30, 30));

        cartas = CamisaDAO.listar();

        JPanel painelTopo = new JPanel();
        painelTopo.setBackground(new Color(200, 16, 46));
        painelTopo.setLayout(new FlowLayout(FlowLayout.CENTER, 30, 15));

        JLabel titulo = new JLabel("SUPER TRUNFO - MENGÃO");
        titulo.setFont(new Font("Arial", Font.BOLD, 26));
        titulo.setForeground(Color.WHITE);

        btnJogar = new JButton("Jogue Aqui");
        btnJogar.setFont(new Font("Arial", Font.BOLD, 16));
        btnJogar.setBackground(Color.BLACK);
        btnJogar.setForeground(Color.WHITE);
        btnJogar.setFocusPainted(false);
        btnJogar.setCursor(new Cursor(Cursor.HAND_CURSOR));

        painelTopo.add(titulo);
        painelTopo.add(btnJogar);

        JPanel painelCartas = new JPanel();
        painelCartas.setLayout(new GridLayout(1, 2, 40, 0));
        painelCartas.setBackground(new Color(30, 30, 30));
        painelCartas.setBorder(BorderFactory.createEmptyBorder(20, 50, 20, 50));

        areaJogador = criarAreaCarta("Sua Carta");
        areaMaquina = criarAreaCarta("Carta da Máquina");

        painelCartas.add(areaJogador);
        painelCartas.add(areaMaquina);

        JPanel painelBaixo = new JPanel();
        painelBaixo.setBackground(new Color(30, 30, 30));
        painelBaixo.setLayout(new FlowLayout(FlowLayout.CENTER, 0, 20));

        resultado = new JLabel("Clique no botão acima para começar!");
        resultado.setFont(new Font("Arial", Font.BOLD, 24));
        resultado.setForeground(new Color(255, 215, 0));

        painelBaixo.add(resultado);

        add(painelTopo, BorderLayout.NORTH);
        add(painelCartas, BorderLayout.CENTER);
        add(painelBaixo, BorderLayout.SOUTH);

        btnJogar.addActionListener(e -> jogar());

        setVisible(true);
    }

    private JTextArea criarAreaCarta(String tituloDaBorda) {
        JTextArea area = new JTextArea(8, 20);
        area.setEditable(false);
        area.setFont(new Font("Monospaced", Font.BOLD, 16));
        area.setBackground(new Color(245, 245, 245));
        area.setForeground(Color.BLACK);
        area.setMargin(new Insets(15, 15, 15, 15));

        Border linha = BorderFactory.createLineBorder(new Color(200, 16, 46), 4);
        TitledBorder bordaTitulo = BorderFactory.createTitledBorder(linha, tituloDaBorda);
        bordaTitulo.setTitleColor(Color.BLACK);
        bordaTitulo.setTitleFont(new Font("Arial", Font.BOLD, 16));

        area.setBorder(bordaTitulo);
        return area;
    }

    private void jogar() {
        if (cartas == null || cartas.size() < 2) {
            JOptionPane.showMessageDialog(this, "Erro: Não há cartas suficientes no banco de dados!", "Erro", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Random r = new Random();

        Camisa jogador = cartas.get(r.nextInt(cartas.size()));
        Camisa maquina;
        
        do {
            maquina = cartas.get(r.nextInt(cartas.size()));
        } while (maquina.id == jogador.id);

        mostrarCarta(areaJogador, jogador);
        mostrarCarta(areaMaquina, maquina);

        String res = JogoController.jogar(jogador, maquina);
        resultado.setText(res);
    }

    private void mostrarCarta(JTextArea area, Camisa c) {
        area.setText(
            "Manto: " + c.nome + "\n\n" +
            "Ano:           " + c.ano + "\n" +
            "Partidas:      " + c.partidas + "\n" +
            "Vitórias:      " + c.vitorias + "\n" +
            "Derrotas:      " + c.derrotas + "\n" +
            "Gols Pró:      " + c.golsPro + "\n" +
            "Gols Contra:   " + c.golsContra
        );
    }
}