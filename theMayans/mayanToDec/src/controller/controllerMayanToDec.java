package controller;

import java.util.Scanner;

public class controllerMayanToDec {
	Scanner sc = new Scanner (System.in);

	public void menu () {
		System.out.println("================================= The Mayans ================================\n"
				         + " Vamos fazer a conversão de maia (sistema vigesimal - base 20) para decimal!\n"
				         + "                              . = 1 | - = 5 | * = 0\n"
				         + "Cada ''camada'' de N (20^N,começando de 20^0 )é separada por espaço ( ) e é \n"
				         + "lida da esquerda para direita.\n\n "
				         + " Exemplo: |. --..| 1° camada: 5+5+1+1 = 12 | 2° camada: . = 1 |\n "
				         + "Agora passamos para base 20: '12' na 1° camada vira '12 * 20^0 = 12' e\n "
				         + "'1' na 2° camada vira '1 * 20^1 = 20' -> 20 + 12 = 32\n\n"
				         + "Aviso: Não serão convertidos números que passem da 8° camada (20^7) e o \n"
				         + "programa encerra automáticamente após converter '*' para '0'\n"
				         + "==============================================================================\n");
		converte();
	}
	
	private void converte() {
		System.out.print("Maia: ");
		String maiaN = sc.nextLine();
		String[] vmaia = maiaN.split(" ");
		
		if (vmaia.length > 8) {
			System.out.println("Não serão convertidos números que passem da 8° camada (20^7)");
			converte();
		} else {
			
			int pot = vmaia.length - 1;
			long total = 0;
			
			for (String elemento : vmaia) {
				int somanivel = 0;
				for (int i = 0; i < elemento.length(); i++) {
					char l = elemento.charAt(i); 
					
					switch (l) {
						case '.': somanivel += 1; break;
						case '-': somanivel += 5; break;
						case '*': somanivel += 0; break;
					}
				}
				total += somanivel * ((long) Math.pow(20, pot));
				pot -= 1;
			}
			
			System.out.println("Decimal: " + total);
			if (total == 0) {
				return;
			} else {
				converte();
			}
		}
	}
}

