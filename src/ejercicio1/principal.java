package ejercicio1;

import javax.xml.transform.Source;

public class principal {

    public static void main(String[] args) {
        int[] numeros = new int[5];
        utilidades util = new utilidades();
        util.leer(numeros);
        System.out.println("Los datos son");
        util.imprimir(numeros);
    }

}
