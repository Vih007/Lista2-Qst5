package Lista;

//ProcessadorMinusculo.java
//Implementa a lógica de conversão para minúsculo
public class ProcessadorMinusculo extends ProcessadorTexto {

 @Override
 protected char[] converterCaracteres(char[] chars) {
     System.out.println("Passo 2: Convertendo caracteres para minúsculo.");
     char[] resultado = new char[chars.length];

     for (int i = 0; i < chars.length; i++) {
         // Lógica de conversão: Usando o método toLowerCase
         resultado[i] = Character.toLowerCase(chars[i]);
     }
     return resultado;
 }
}