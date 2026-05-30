/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package main;
import view.CadastraCliente;
import model.Cliente;
import java.util.ArrayList;
import javax.swing.JFrame;
/**
 *
 * @author Vinicius Dias
 */
public class Pizzaria {

    public static void main(String[] args) {
        ArrayList<Cliente> listaClientes = new ArrayList<>();
        JFrame janela = new JFrame("Pizzaria - Sistema de Cadastro");
        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        janela.setSize(800, 600);
        janela.setLocationRelativeTo(null);
        
        CadastraCliente telaCadastro = new CadastraCliente( listaClientes , -1, null); // -1 == cadastro de cliente
        janela.add(telaCadastro);
        
        janela.setVisible(true);
        
    }
}
