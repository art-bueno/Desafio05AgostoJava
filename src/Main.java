import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public static void main(String[] args) {
    JFrame frame = new JFrame("Formulário de contrato");
    frame.setSize(400,400);
    frame.setDefaultCloseOperation((JFrame.EXIT_ON_CLOSE));

    JPanel panel = new JPanel();
    panel.setLayout(new FlowLayout());

    JLabel nomeLabel = new JLabel("Nome:");
    JTextField nomeField = new JTextField(20);

    JLabel comentarioLabel = new JLabel("Comentario:");
    JTextArea comentarioArea = new JTextArea(5,20);

    JLabel interesseAWS = new JLabel("Tem interesse em AWS?");
    JRadioButton radioSim = new JRadioButton("Sim");
    JRadioButton radioNao = new JRadioButton("Não");
    ButtonGroup grupo = new ButtonGroup();
    grupo.add(radioSim);
    grupo.add(radioNao);

    JButton enviarButton = new JButton("Enviar");

    panel.add(nomeLabel);
        panel.add(nomeField);
        panel.add(comentarioLabel);
        panel.add(comentarioArea);
        panel.add(interesseAWS);
        panel.add(radioSim);
        panel.add(radioNao);
        panel.add(enviarButton);

        enviarButton.addActionListener(e -> {
            String nome = nomeField.getText();
            String comentario = comentarioArea.getText();
            System.out.println("Nome: " + nome + ", COmentário: " + comentario);
        });

        enviarButton.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                enviarButton.setText("Clique para enviar");
            }
            public void mouseExited(MouseEvent e) {
                enviarButton.setText("Enviar");
            }
        });

        frame.add(panel);
        frame.setVisible(true);

}
