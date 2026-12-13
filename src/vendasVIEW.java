import java.util.ArrayList;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;

/** Tela que mostra somente os produtos com status Vendido. */
public class vendasVIEW extends JFrame {

    private final DefaultTableModel modelo;
    private final JTable tabela;

    public vendasVIEW() {
        setTitle("Sistema de Leilões - Vendas");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(600, 360);
        setLocationRelativeTo(null);

        modelo = new DefaultTableModel(
                new Object[]{"ID", "Nome", "Valor", "Status"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tabela = new JTable(modelo);

        JButton atualizar = new JButton("Atualizar");
        atualizar.addActionListener(e -> listarProdutosVendidos());
        JButton fechar = new JButton("Voltar");
        fechar.addActionListener(e -> dispose());

        javax.swing.JPanel botoes = new javax.swing.JPanel();
        botoes.add(atualizar);
        botoes.add(fechar);

        setLayout(new java.awt.BorderLayout(8, 8));
        add(new javax.swing.JLabel("Produtos vendidos", javax.swing.SwingConstants.CENTER),
                java.awt.BorderLayout.NORTH);
        add(new JScrollPane(tabela), java.awt.BorderLayout.CENTER);
        add(botoes, java.awt.BorderLayout.SOUTH);

        listarProdutosVendidos();
    }

    private void listarProdutosVendidos() {
        modelo.setRowCount(0);
        ProdutosDAO dao = new ProdutosDAO();
        ArrayList<ProdutosDTO> vendidos = dao.listarProdutosVendidos();
        for (ProdutosDTO produto : vendidos) {
            modelo.addRow(new Object[]{
                produto.getId(), produto.getNome(), produto.getValor(), produto.getStatus()
            });
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new vendasVIEW().setVisible(true));
    }
}