package Vetores.service;

public class VetorService 
{

    // Método para identificar o maior número par
	
    public static Integer encontrarMaiorPar(int[] numeros) 
    {

        Integer maiorPar = null;

        for (int numero : numeros) 
        {

            if (numero % 2 == 0) 
            {

                if (maiorPar == null || numero > maiorPar) 
                {
                    maiorPar = numero;
                }
            }
        }

        return maiorPar;
    }

    // Método para identificar o menor número ímpar
    
    public static Integer encontrarMenorImpar(int[] numeros) 
    {

        Integer menorImpar = null;

        for (int numero : numeros) 
        {

            if (numero % 2 != 0) 
            {

                if (menorImpar == null || numero < menorImpar) 
                {
                    menorImpar = numero;
                }
            }
        }

        return menorImpar;
    }

    // Método para calcular a soma
    
    public static int calcularSoma(int[] numeros) 
    {

        int soma = 0;

        for (int numero : numeros) 
        {
            soma += numero;
        }

        return soma;
    }

    // Método para calcular a média
    
    public static double calcularMedia(int[] numeros) 
    {

        int soma = calcularSoma(numeros);

        return (double) soma / numeros.length;
    }
}
