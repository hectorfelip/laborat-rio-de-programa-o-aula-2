import java.util.Scanner;

public class atividade2 {
    public static void main(String[] args){
        Scanner leitor = new Scanner(System.in);

        //PERIMETRO
        System.out.println("Calcular perimetro do quadrado!");
        System.out.println();

        System.out.println("Escolha um valor");
        double valor = leitor.nextDouble();

        double perimetro = valor*4;

        System.out.println(perimetro);
        System.out.println();
        System.out.println("==========================================");

        //AREA DO CIRCULO
        System.out.println("Calcular a area do circulo!");
        System.out.println();

        System.out.println("Defina o valor do raio: ");
        double raio = leitor.nextDouble();

        double areacirc = 3.14*raio*raio;
        
        System.out.println(areacirc);
        System.out.println();
        System.out.println("==========================================");

        //KM PARA CENTIMETROS
        System.out.println("Converter km para cm!");
        System.out.println();
        
        System.out.println("Defina o valor do km: ");
        double km = leitor.nextDouble();

        double centimetros = km * 100000;

        System.out.println(centimetros);
        System.out.println();
        System.out.println("==========================================");

        //WATTS PARA KWH
        System.out.println("Converter watts para kwh!");
        System.out.println();
        
        System.out.println("Defina o valor de watt: ");
        double watts = leitor.nextDouble();
        System.out.println("Defina quantas horas de uso: ");
        int horas = leitor.nextInt();

        double kilowh = (watts*horas)/1000;
        
        System.out.println(kilowh);
        System.out.println();
        System.out.println("==========================================");

        //VELOCIDADE MEDIA
        System.out.println("Calcular velocidade media!");
        System.out.println();
        
        System.out.println("Defina o valor da distancia em km: ");
        double distancia = leitor.nextDouble();
        System.out.println("Defina o tempo passado: ");
        double tempo = leitor.nextDouble();

        double vm = distancia/tempo;

        System.out.println(vm);
        System.out.println();
        System.out.println("==========================================");

        //ACRESCIMO 15%
        System.out.println("Calcular acrescimo!");
        System.out.println();
        
        System.out.println("Defina o valor: ");
        double preço = leitor.nextDouble();

        double acrescimo = preço * 0.15;

        double preçoacrecido = preço + acrescimo;

        System.out.println(preçoacrecido);
        System.out.println();
        System.out.println("==========================================");

        //LITROS PARA MILILITROS
        System.out.println("Coverter de litros de leite para litros!");
        System.out.println();

        System.out.println("Defina quantos litros: ");
        double liter = leitor.nextDouble();

        double ml = liter * 1000;

        System.out.println(ml);
        System.out.println();
        System.out.println("==========================================");

        //AREA TRAPEZIO
        System.out.println("Calcular area do trapezio!");
        System.out.println();

        System.out.println("Defina o valor da base maior: ");
        double bsmaior = leitor.nextDouble();
        System.out.println("Defina o valor da base menor: ");
        double bsmenor = leitor.nextDouble();
        System.out.println("Defina o valor da altura: ");
        double h = leitor.nextDouble();

        double areatrapezio = (bsmaior+bsmenor)*h/2;

        System.out.println(areatrapezio);
        System.out.println();
        System.out.println("==========================================");

        //SEGUNDOS PARA MINUTOS
        System.out.println("Converter de segundos para minutos!");
        System.out.println();

        System.out.println("Defina quantos segundos: ");
        double sec = leitor.nextDouble();

        double min = sec/60;

        System.out.println(min);
        System.out.println();
        System.out.println("==========================================");

        //TOTAL DE MINUTOS DE ESTUDO
        System.out.println("Calcular total de minutos estudados!");
        System.out.println();

        System.out.println("Defina quantas horas de estudo: ");
        double tempestudo = leitor.nextDouble();

        double horasestudo = tempestudo*60;

        System.out.println(horasestudo);
        System.out.println();
        System.out.println("==========================================");

    }
}
