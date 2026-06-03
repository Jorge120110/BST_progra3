package umg.edu.progra.arboles;

/**
 * Clase principal que demuestra el uso del Arbol Binario de Busqueda (BST)
 * implementado manualmente, sin usar librerias como java.util.
 *
 * Ejecucion sugerida:
 *   1. mvn compile
 *   2. mvn exec:java -Dexec.mainClass="umg.edu.progra.arboles.Principal"
 *
 * @author Walter Cordova
 */
public class Principal {

    public static void main(String[] args) {

        ArbolBinarioBusqueda arbol = crearArbolBase();

        System.out.println("===== Arbol Binario de Busqueda =====");
        System.out.println("Tamanio: " + arbol.tamanio());
        System.out.println("Altura:  " + arbol.altura());
        System.out.println("Minimo:  " + arbol.minimo());
        System.out.println("Maximo:  " + arbol.maximo());
        System.out.println("Hojas:   " + arbol.contarHojas());

        System.out.println("\n--- Representacion visual (rotada 90 grados) ---");
        arbol.imprimirArbol();

        System.out.println("\n--- Recorridos ---");
        System.out.print("InOrden    (ascendente): ");
        arbol.inOrden();

        System.out.print("PreOrden   (raiz primero): ");
        arbol.preOrden();

        System.out.print("PostOrden  (raiz al final): ");
        arbol.postOrden();

        System.out.print("Por niveles (BFS):         ");
        arbol.recorridoPorNiveles();

        System.out.println("\n--- Busquedas ---");
        System.out.println("Contiene 40? " + arbol.contiene(40));
        System.out.println("Contiene 99? " + arbol.contiene(99));

        System.out.println("\n--- Eliminacion ---");
        System.out.println("Eliminando 20 (nodo con 1 hijo)...");
        arbol.eliminar(20);
        System.out.print("InOrden tras eliminar 20: ");
        arbol.inOrden();

        System.out.println("Eliminando 30 (nodo con 2 hijos)...");
        arbol.eliminar(30);
        System.out.print("InOrden tras eliminar 30: ");
        arbol.inOrden();

        System.out.println("Eliminando 50 (raiz)...");
        arbol.eliminar(50);
        System.out.print("InOrden tras eliminar la raiz: ");
        arbol.inOrden();

        System.out.println("\n--- Estado final ---");
        arbol.imprimirArbol();
        System.out.println("Tamanio final: " + arbol.tamanio());
        System.out.println("Altura final:  " + arbol.altura());

        demostrarProblema1();
        demostrarProblema2();
        demostrarProblema3();
        demostrarProblema4();
        demostrarProblema5();
    }

    private static ArbolBinarioBusqueda crearArbolBase() {
        /*
         * Insertamos estos valores para formar el siguiente BST:
         *
         *               50
         *              /  \
         *            30    70
         *           /  \   / \
         *          20  40 60  80
         *         /
         *        10
         */
        int[] valores = { 50, 30, 70, 20, 40, 60, 80, 10 };
        return crearArbol(valores);
    }

    private static ArbolBinarioBusqueda crearArbol(int[] valores) {
        ArbolBinarioBusqueda arbol = new ArbolBinarioBusqueda();
        for (int i = 0; i < valores.length; i++) {
            arbol.insertar(valores[i]);
        }
        return arbol;
    }

    private static void demostrarProblema1() {
        ArbolBinarioBusqueda arbol = crearArbolBase();

        System.out.println("\n===== Problema 1: contarNodos recursivo =====");
        System.out.println("Tamanio con campo:       " + arbol.tamanio());
        System.out.println("Conteo recursivo:        " + arbol.contarNodos());
        System.out.println("Coinciden?               " + (arbol.tamanio() == arbol.contarNodos()));

        arbol.insertar(90);
        arbol.eliminar(20);

        System.out.println("Tras insertar 90 y eliminar 20:");
        System.out.println("Tamanio con campo:       " + arbol.tamanio());
        System.out.println("Conteo recursivo:        " + arbol.contarNodos());
        System.out.println("Coinciden?               " + (arbol.tamanio() == arbol.contarNodos()));
    }

    private static void demostrarProblema2() {
        ArbolBinarioBusqueda balanceado = crearArbol(new int[] { 50, 30, 70, 20, 40, 60, 80 });
        ArbolBinarioBusqueda desbalanceado = crearArbol(new int[] { 1, 2, 3, 4, 5 });

        System.out.println("\n===== Problema 2: esBalanceado =====");
        System.out.print("Arbol balanceado inOrden:       ");
        balanceado.inOrden();
        System.out.println("Esta balanceado?                " + balanceado.esBalanceado());

        System.out.print("Arbol desbalanceado inOrden:    ");
        desbalanceado.inOrden();
        System.out.println("Esta balanceado?                " + desbalanceado.esBalanceado());
    }

    private static void demostrarProblema3() {
        ArbolBinarioBusqueda valido = crearArbolBase();
        ArbolBinarioBusqueda roto = crearArbolBase();

        Nodo raizRota = roto.getRaiz();
        raizRota.izquierdo.dato = 90;

        System.out.println("\n===== Problema 3: esBSTValido =====");
        System.out.print("BST correcto inOrden:       ");
        valido.inOrden();
        System.out.println("Es BST valido?              " + valido.esBSTValido());

        System.out.print("BST roto inOrden:           ");
        roto.inOrden();
        System.out.println("Es BST valido?              " + roto.esBSTValido());
    }

    private static void demostrarProblema4() {
        ArbolBinarioBusqueda arbol = crearArbolBase();

        System.out.println("\n===== Problema 4: ancestroComunMasBajo =====");
        System.out.println("LCA(10, 40): " + arbol.ancestroComunMasBajo(10, 40));
        System.out.println("LCA(10, 80): " + arbol.ancestroComunMasBajo(10, 80));
        System.out.println("LCA(60, 80): " + arbol.ancestroComunMasBajo(60, 80));

        try {
            System.out.println("LCA(10, 999): " + arbol.ancestroComunMasBajo(10, 999));
        } catch (IllegalArgumentException ex) {
            System.out.println("LCA(10, 999): " + ex.getMessage());
        }
    }

    private static void demostrarProblema5() {
        ArbolBinarioBusqueda arbol = crearArbolBase();

        System.out.println("\n===== Problema 5: invertir arbol =====");
        System.out.println("Antes de invertir:");
        arbol.imprimirArbol();
        System.out.print("InOrden: ");
        arbol.inOrden();

        arbol.invertir();

        System.out.println("Despues de invertir:");
        arbol.imprimirArbol();
        System.out.print("InOrden: ");
        arbol.inOrden();
    }
}
