package Lista;

//ProcessadorMaiusculo.java
//Implementa a lógica de conversão para MAIÚSCULO
public class ProcessadorMaiusculo extends ProcessadorTexto {

 @Override
 protected char[] converterCaracteres(char[] chars) {
     System.out.println("Passo 2: Convertendo caracteres para MAIÚSCULO.");
     char[] resultado = new char[chars.length];
     
     for (int i = 0; i < chars.length; i++) {
         // Lógica de conversão: Usando o método toUpperCase
         resultado[i] = Character.toUpperCase(chars[i]);
     }
     return resultado;
 }
}