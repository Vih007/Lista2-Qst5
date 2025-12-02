package Lista;

//ProcessadorTexto.java
//Define o esqueleto do algoritmo (Template Method)
public abstract class ProcessadorTexto {

 // O Template Method: Define a ordem fixa de execução
 public final String processar(String entrada) {
     System.out.println("\n--- Iniciando Processamento ---");
     
     // 1. Extrair Caracteres (Etapa Comum)
     char[] caracteres = extrairCaracteres(entrada);
     
     // 2. Converter (Etapa Variável / Gancho)
     char[] caracteresConvertidos = converterCaracteres(caracteres);
     
     // 3. Juntar Caracteres (Etapa Comum)
     String resultado = juntarCaractares(caracteresConvertidos);
     
     System.out.println("Resultado: " + resultado);
     return resultado;
 }

 // Etapa Comum 1: Implementada na classe base
 private char[] extrairCaracteres(String texto) {
     System.out.println("Passo 1: Extraindo caracteres.");
     // Implementação real
     return texto.toCharArray();
 }

 // Etapa Comum 3: Implementada na classe base
 private String juntarCaractares(char[] chars) {
     System.out.println("Passo 3: Juntando caracteres convertidos.");
     // Implementação real
     return new String(chars);
 }

 // Etapa Variável 2 (Gancho): Deve ser implementada pelas subclasses
 protected abstract char[] converterCaracteres(char[] chars);
}