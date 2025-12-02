package Lista;

public class TemplateMethodDemo {

    public static void main(String[] args) {
        String textoOriginal = "ExEmPlO De TeXtO Para PrOcEsSaMeNtO.";
        
        System.out.println("=================================================");
        System.out.println("Texto Original: " + textoOriginal);
        System.out.println("=================================================");

        // Processador 1: Conversão para Maiúsculo
        ProcessadorTexto processadorMaiusculo = new ProcessadorMaiusculo();
        System.out.println("-> UTILIZANDO PROCESSADOR MAIÚSCULO");
        processadorMaiusculo.processar(textoOriginal);

        // Processador 2: Conversão para Minúsculo
        ProcessadorTexto processadorMinusculo = new ProcessadorMinusculo();
        System.out.println("\n-> UTILIZANDO PROCESSADOR MINÚSCULO");
        processadorMinusculo.processar(textoOriginal);
    }
}