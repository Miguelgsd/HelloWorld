package projeto1;
import java.util.Scanner;

public class atividade2 {
    public static void main (String[] args){
        float bim1, bim2, media;
        int peso1 = 2, peso2 = 3;
        Scanner input = new Scanner(System.in);

        System.out.print("Insira a nota do 1° bimestre: ");
        bim1 = input.nextInt();

        System.out.print("Insira a nota do 2° bimestre: ");
        bim2 = input.nextInt();

        media = ((bim1 * peso1) + (bim2 * peso2)) / (peso1 + peso2);

        System.out.println("\n\n-------------------------------\n");
        System.out.print("A média geral foi: " + media);
    }
}