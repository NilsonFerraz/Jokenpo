/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package jokenpo_new;
import static java.lang.Math.random;
import java.util.Random;
import javax.swing.JOptionPane;
/**
 *
 * @author Nilson
 */
public class Jokenpo_New {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Random sorte = new Random();
        
        int jogadorPontos = 0;
        int pcPontos = 0;
        boolean continuar = true;
        
        String [] itens = {"Pedra", "Papel", "Tesoura"};
        
        JOptionPane.showMessageDialog(null, "Bem-vindo ao Jogo",
               "Jokenpo",
               JOptionPane.INFORMATION_MESSAGE );
        String nome = JOptionPane.showInputDialog(null, "Qual seu nome?",
               "Assistente de atendimento da Pizzaria",
               JOptionPane.QUESTION_MESSAGE);
         
        while(continuar){
            
            int escolhaJogador = JOptionPane.showOptionDialog(null, nome + ", qual item voce deseja escolher?", 
               "Jokenpo", JOptionPane.DEFAULT_OPTION,//--> 2º OPÇAO 
               JOptionPane.WARNING_MESSAGE,// ÍCONE DE AVIDO
               null,//o segundo null tem haver com o icone padrão
               itens,
              itens[0] );
            
            if(escolhaJogador == -1){
            JOptionPane.showMessageDialog(null,"Jogo encerrado"+  "\n\n" + nome + ", até breve!",
               "Jokenpo",
               JOptionPane.WARNING_MESSAGE);
            System.exit(0);
        }
            int escolhaPC = sorte.nextInt(3); 
            String resultado;
            
            if(escolhaPC == escolhaJogador){
                resultado = "Empate";
                JOptionPane.showMessageDialog(null, resultado,
               "Jokenpo",
               JOptionPane.INFORMATION_MESSAGE );
            }else if((escolhaJogador == 0 && escolhaPC == 2) ||  // Pedra ganha da Tesoura
                       (escolhaJogador == 1 && escolhaPC == 0) ||  // Papel ganha da Pedra
                       (escolhaJogador == 2 && escolhaPC == 1)) {  // Tesoura ganha do Papel
                resultado = "Você venceu!";
                JOptionPane.showMessageDialog(null, resultado,
               "Jokenpo",
               JOptionPane.INFORMATION_MESSAGE );
                jogadorPontos++;
            }else{
                resultado = "Você PERDEU!";
                JOptionPane.showMessageDialog(null, resultado,
               "Jokenpo",
               JOptionPane.INFORMATION_MESSAGE );
                pcPontos++;       
            }
            
            JOptionPane.showMessageDialog(null,
                    "Voce escolheu: " + itens[escolhaJogador]+
                     "\nO oponente escolheu: " + itens[escolhaPC]+
                      "\n\n" + resultado + 
                      "\n\nPlacar: \nVocê: " + jogadorPontos + 
                       "   |   Oponente: " + pcPontos,
               "Jokenpo",
               JOptionPane.INFORMATION_MESSAGE );
            
            int resposta = JOptionPane.showConfirmDialog(null, nome + ", deseja continuar?", 
               "Assistente de atendimento da Pizzaria", JOptionPane.YES_NO_OPTION,
               JOptionPane.QUESTION_MESSAGE);
            if(resposta != JOptionPane.YES_OPTION){
                continuar = false;
            }
        
        } 
        JOptionPane.showMessageDialog(null,"Jogo encerrado"+  "\n\n" + nome + ", até breve!",
               "Jokenpo",
               JOptionPane.WARNING_MESSAGE);
            System.exit(0);
        
    }
    
}
