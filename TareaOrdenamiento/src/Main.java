import java.util.Arrays;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        //Se le pide al usuario el tamaño del arreglo
        System.out.print("¿Cuántas palabras quiere guardar? ");
        int tamanio = sc.nextInt();
        sc.nextLine();

        //Se llena el arreglo con las palabras del usuario
        String[] palabras = new String[tamanio];
        for (int i = 0; i < tamanio; i++) {
            System.out.print("Palabra " + (i + 1) + ": ");
            palabras[i] = sc.nextLine();
        }

        System.out.println("\nArreglo original: " + Arrays.toString(palabras));

        //Menu para elegir el algoritmo de ordenamiento
        System.out.println("\n1. Seleccion");
        System.out.println("2. Insercion");
        System.out.println("3. Burbuja");
        System.out.println("4. Mezcla");
        System.out.println("5. Rapido");
        System.out.print("Elija una opcion: ");
        int opcion = sc.nextInt();
        sc.nextLine();

        //Se llama al algoritmo elegido y se guarda el resultado en palabras
        if (opcion == 1)      ordenarSeleccion(palabras);
        else if (opcion == 2) palabras = ordenarInsercion(palabras);
        else if (opcion == 3) ordenarBurbuja(palabras);
        else if (opcion == 4) ordenarMezcla(palabras, 0, palabras.length - 1);
        else if (opcion == 5) ordenarRapido(palabras, 0, palabras.length - 1);
        else { System.out.println("Opcion invalida."); return; }

        System.out.println("Arreglo ordenado: " + Arrays.toString(palabras));

        //Se le pide al usuario la palabra a buscar
        System.out.print("\n¿Qué palabra desea buscar? ");
        String buscar = sc.nextLine();

        int resultado = busquedaBinaria(palabras, buscar);

        if (resultado == -1)
            System.out.println("Palabra \"" + buscar + "\" no encontrada.");
        else
            System.out.println("Palabra \"" + buscar + "\" encontrada en la posicion " + resultado + ".");
    }

    //Ordenamiento por Seleccion - O(n^2)
    // En cada pasada encuentra el elemento minimo de la parte no ordenada y lo intercambia con la posicion actual
    public static void ordenarSeleccion(String[] palabras) {
        int n = palabras.length;
        int minimo;
        String temp;

        for (int i = 0; i < n - 1; i++) {
            minimo = i;

            for (int j = i + 1; j < n; j++) {
                if (palabras[j].compareToIgnoreCase(palabras[minimo]) < 0)
                    minimo = j;
            }

            temp = palabras[i];
            palabras[i] = palabras[minimo];
            palabras[minimo] = temp;
        }
    }

    //Ordenamiento por Insercion - O(n^2)
    //Toma cada elemento y lo inserta en su lugar correcto dentro de la parte ya ordenada, desplazando los mayores a la derecha
    public static String[] ordenarInsercion(String[] palabras) {
        int n = palabras.length;
        String[] nuevo = new String[n];
        int posicion = 0;
        int insertados = 0;

        for (int i = 0; i < n; i++) {
            if (i == 0) {
                nuevo[i] = palabras[i];
                insertados++;
                continue;
            }

            //Busca la posicion correcta donde insertar el elemento actual
            posicion = insertados; // por defecto va al final
            for (int j = 0; j < insertados; j++) {
                if (palabras[i].compareToIgnoreCase(nuevo[j]) <= 0) {
                    posicion = j;
                    break;
                }
            }

            //Desplaza los elementos mayores una posicion a la derecha
            for (int k = insertados; k > posicion; k--)
                nuevo[k] = nuevo[k - 1];

            nuevo[posicion] = palabras[i];
            insertados++;
        }

        return nuevo;
    }

    //Ordenamiento por Burbuja - O(n^2)
    //Compara pares adyacentes e intercambia si estan en desorden
    public static void ordenarBurbuja(String[] palabras) {
        int n = palabras.length;
        String temp;

        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (palabras[j].compareToIgnoreCase(palabras[j + 1]) > 0) {
                    temp = palabras[j];
                    palabras[j] = palabras[j + 1];
                    palabras[j + 1] = temp;
                }
            }
        }
    }

    //Ordenamiento por Mezcla - O(n log n)
    //Divide el arreglo en mitades recursivamente y luego las combina ordenadas
    public static void ordenarMezcla(String[] palabras, int izq, int der) {
        if (izq >= der) return;

        int medio = (izq + der) / 2;

        ordenarMezcla(palabras, izq, medio);
        ordenarMezcla(palabras, medio + 1, der);

        //Combina las dos mitades ya ordenadas
        String[] izquierda = new String[medio - izq + 1];
        String[] derecha   = new String[der - medio];

        for (int i = 0; i < izquierda.length; i++) izquierda[i] = palabras[izq + i];
        for (int j = 0; j < derecha.length; j++)   derecha[j]   = palabras[medio + 1 + j];

        int i = 0, j = 0, k = izq;

        while (i < izquierda.length && j < derecha.length) {
            if (izquierda[i].compareToIgnoreCase(derecha[j]) <= 0)
                palabras[k++] = izquierda[i++];
            else
                palabras[k++] = derecha[j++];
        }

        while (i < izquierda.length) palabras[k++] = izquierda[i++];
        while (j < derecha.length)   palabras[k++] = derecha[j++];
    }

    //Ordenamiento Rapido - O(n log n) promedio, O(n^2) peor caso
    //Elige un pivote, coloca los menores a su izquierda y los mayores a su derecha, luego repite recursivamente en cada parte
    public static void ordenarRapido(String[] palabras, int bajo, int alto) {
        if (bajo >= alto) return;

        String pivote = palabras[alto];
        int i = bajo - 1;
        String temp;

        for (int j = bajo; j < alto; j++) {
            if (palabras[j].compareToIgnoreCase(pivote) <= 0) {
                i++;
                temp = palabras[i];
                palabras[i] = palabras[j];
                palabras[j] = temp;
            }
        }

        temp = palabras[i + 1];
        palabras[i + 1] = palabras[alto];
        palabras[alto] = temp;

        int indicePivote = i + 1;

        ordenarRapido(palabras, bajo, indicePivote - 1);
        ordenarRapido(palabras, indicePivote + 1, alto);
    }

    //Busqueda Binaria - O(log n)
    //Requiere el arreglo ordenado. Divide el intervalo a la mitad en cada paso hasta encontrar el dato o agotar el arreglo
    public static int busquedaBinaria(String[] palabras, String buscar) {
        int izquierdo = 0;
        int derecho = palabras.length - 1;

        while (izquierdo <= derecho) {
            int pivote = (izquierdo + derecho) / 2;
            int comparacion = palabras[pivote].compareToIgnoreCase(buscar);

            if (comparacion == 0)
                return pivote;
            else
                if (comparacion < 0) izquierdo = pivote + 1;
            else derecho = pivote - 1;
        }

        return -1;
    }
}