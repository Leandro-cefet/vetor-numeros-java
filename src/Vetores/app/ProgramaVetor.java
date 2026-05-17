package Vetores.app;

import javax.swing.JOptionPane;

import Vetores.service.VetorService;

public class ProgramaVetor {

    public static void main(String[] args) {

        int[] numeros = new int[5];

        // Solicita a entrada dos números
        
        for (int i = 0; i < numeros.length; i++) 
        {

            boolean entradaValida = false;

            while (!entradaValida) 
            {

                try 
                {

                    String entrada = JOptionPane.showInputDialog("Digite o " + (i + 1) + "º número inteiro:");

                    numeros[i] = Integer.parseInt(entrada);

                    entradaValida = true;

                } 
                catch (NumberFormatException erro) 
                {

                    JOptionPane.showMessageDialog(null,"Erro! Digite apenas números inteiros.");
                }
            }
        }

        // Chamando os métodos da lógica
        
        Integer maiorPar = VetorService.encontrarMaiorPar(numeros);

        Integer menorImpar = VetorService.encontrarMenorImpar(numeros);

        int soma = VetorService.calcularSoma(numeros);

        double media = VetorService.calcularMedia(numeros);

        // Montando resultado final
        
        String resultado = "RESULTADOS\n\n";

        // Verifica se existe número par
        
        if (maiorPar != null) 
        {
            resultado += "Maior número par: " + maiorPar + "\n";
        } 
        else 
        {
            resultado += "Não existe número par.\n";
        }

        // Verifica se existe número ímpar
        
        if (menorImpar != null) 
        {
            resultado += "Menor número ímpar: " + menorImpar + "\n";
        } 
        else 
        {
            resultado += "Não existe número ímpar.\n";
        }

        resultado += "Soma total dos valores: " + soma + "\n";
        resultado += "Média dos valores: " + media;

        // Mostra o resultado
        
        JOptionPane.showMessageDialog(null, resultado);
    }
}