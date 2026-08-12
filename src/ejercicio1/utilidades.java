
package ejercicio1;

import java.util.Scanner;


public class utilidades {
    public void leer(int []num){
        Scanner leer=new Scanner(System.in);
        for (int i = 0; i < num.length; i++) {
            System.out.println("Escriba el dato: "+(i+1)+": ");
            num[i]=leer.nextInt();
        }
    }
    public void imprimir(int []num){
        for (int i = 0; i < num.length; i++) {
            System.out.println(num[i]);
        }
    }
    public void multArreglo(int[] num, int a){
        for (int i = 0; i < num.length; i++) {
            num[i]=num[i]*a;
        }
    }
   public void sumArreglo(int[] num, int a){
        for (int i = 0; i < num.length; i++) {
            num[i]=num[i]*a;
        }
    }
}
