import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    JFrame tela = new JFrame("Cadastro para Adoção");
    tela.setSize(400,600);
    tela.setLayout(null);
    tela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

    JLabel labelNome = new JLabel("Nome");
    labelNome.setBounds(20,20,100,20);
    tela.add(labelNome);

    JTextField nome = new JTextField();
    nome.setBounds(20,45,250,30);
    tela.add(nome);

    JLabel labelIdade = new JLabel("Idade");
    labelIdade.setBounds(20,90,100,20);
    tela.add(labelIdade);

    JTextField idade = new JTextField();
    idade.setBounds(20,115,250,30);
    tela.add(idade);

    JLabel labelTipo = new JLabel("Tipo");
    labelTipo.setBounds(20,160,100,20);
    tela.add(labelTipo);

    JComboBox<String> textTipo = new JComboBox<>();
    textTipo.addItem("Cachorro");
    textTipo.addItem("Gato");
    textTipo.addItem("Papagaio");
    textTipo.addItem("Chinchila");
    textTipo.setBounds(20, 185, 250, 30);
    tela.add(textTipo);

    JLabel labelRaca = new JLabel("Raca");
    labelRaca.setBounds(20,230,100,30);
    tela.add(labelRaca);

    JTextField raca = new JTextField();
    raca.setBounds(20,255,250,30);
    tela.add(raca);

    JLabel labelEndereco = new JLabel("Endereco");
    labelEndereco.setBounds(20,300,100,20);
    tela.add(labelEndereco);

    JTextField endereco = new JTextField();
    endereco.setBounds(20, 325, 250, 30);
    tela.add(endereco);

    JLabel labelTelefone = new JLabel("Telefone");
    labelTelefone.setBounds(20,370,100,20);
    tela.add(labelTelefone);

    JTextField telefone = new JTextField();
    telefone.setBounds(20,395,250,30);
    tela.add(telefone);

    // Movido para baixo para não sobrepor o JComboBox
    JButton enviar = new JButton("Enviar");
    enviar.setBounds(20,460,250,40);
    tela.add(enviar);

    enviar.addActionListener(e -> {
        // Correção do SQL para usar as colunas corretas e sem a coluna 'email'
        String sql = "INSERT INTO usuario(nome, idade, tipo, raca, endereco, telefone) VALUES(?,?,?,?,?,?)";

        try {
            Connection conexao = Conexao.conectar();
            PreparedStatement ps = conexao.prepareStatement(sql);

            // Coleta e envia os dados exatos da sua tela para o banco
            ps.setString(1, nome.getText());
            ps.setInt(2, Integer.parseInt(idade.getText())); // Transforma texto em número
            ps.setString(3, textTipo.getSelectedItem().toString());
            ps.setString(4, raca.getText());
            ps.setString(5, endereco.getText());
            ps.setString(6, telefone.getText());

            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Usuário salvo com sucesso!");

            // Limpa os campos da tela após o sucesso
            nome.setText("");
            idade.setText("");
            raca.setText("");
            endereco.setText("");
            telefone.setText("");

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(null, "Erro: Digite apenas números no campo Idade.");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Erro ao salvar: " + ex.getMessage());
            throw new RuntimeException(ex);
        }
    });


    tela.setLocationRelativeTo(null);
    tela.setVisible(true);
}