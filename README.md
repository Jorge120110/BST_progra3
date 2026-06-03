# Arbol Binario de Busqueda en Java

Proyecto Maven para trabajar con un Arbol Binario de Busqueda (BST) implementado manualmente en Java.

El proyecto no usa `java.util.*` ni librerias externas para la estructura del arbol. Las operaciones principales se resuelven con recursividad y, para el recorrido por niveles, se usa una cola enlazada interna creada manualmente.

## Estructura del proyecto

```text
arboles/
|-- pom.xml
|-- README.md
`-- src/main/java/umg/edu/progra/arboles/
    |-- Nodo.java
    |-- ArbolBinarioBusqueda.java
    `-- Principal.java
```

## Compilar y ejecutar

Desde la carpeta del proyecto:

```bash
mvn compile
java -cp target/classes umg.edu.progra.arboles.Principal
```

## Funcionalidad base

La clase `ArbolBinarioBusqueda` ya incluye:

- `insertar(int valor)`
- `buscar(int valor)`
- `contiene(int valor)`
- `eliminar(int valor)`
- `minimo()`
- `maximo()`
- `altura()`
- `tamanio()`
- `contarHojas()`
- `inOrden()`
- `preOrden()`
- `postOrden()`
- `recorridoPorNiveles()`
- `imprimirArbol()`

## Metodos implementados para la tarea

### Problema 1: `contarNodos()`

Cuenta todos los nodos del arbol usando recursividad.

No utiliza el campo interno `tamanio`, por lo que sirve para validar que el contador del arbol coincide con un conteo real de nodos.

Ejemplo de salida:

```text
===== Problema 1: contarNodos recursivo =====
Tamanio con campo:       8
Conteo recursivo:        8
Coinciden?               true
Tras insertar 90 y eliminar 20:
Tamanio con campo:       8
Conteo recursivo:        8
Coinciden?               true
```

### Problema 2: `esBalanceado()`

Verifica si el arbol esta balanceado. Un arbol se considera balanceado cuando, en cada nodo, la diferencia entre la altura del subarbol izquierdo y la altura del subarbol derecho es menor o igual a 1.

Ejemplo de salida:

```text
===== Problema 2: esBalanceado =====
Arbol balanceado inOrden:       20 30 40 50 60 70 80
Esta balanceado?                true
Arbol desbalanceado inOrden:    1 2 3 4 5
Esta balanceado?                false
```

### Problema 3: `esBSTValido()`

Valida que el arbol cumpla la propiedad de BST:

- Todos los nodos del subarbol izquierdo deben ser menores que la raiz.
- Todos los nodos del subarbol derecho deben ser mayores que la raiz.
- La regla debe cumplirse recursivamente en todos los niveles.

La implementacion usa rangos permitidos para cada llamada recursiva.

Ejemplo de salida:

```text
===== Problema 3: esBSTValido =====
BST correcto inOrden:       10 20 30 40 50 60 70 80
Es BST valido?              true
BST roto inOrden:           10 20 90 40 50 60 70 80
Es BST valido?              false
```

### Problema 4: `ancestroComunMasBajo(int a, int b)`

Devuelve el ancestro comun mas bajo, conocido como LCA, entre dos valores existentes en el BST.

Antes de buscar el ancestro, el metodo valida que ambos valores existan. Si alguno no esta en el arbol, lanza `IllegalArgumentException`.

Ejemplo de salida:

```text
===== Problema 4: ancestroComunMasBajo =====
LCA(10, 40): 30
LCA(10, 80): 50
LCA(60, 80): 70
LCA(10, 999): Ambos valores deben existir en el arbol
```

### Problema 5: `invertir()`

Invierte el arbol completo, intercambiando el hijo izquierdo y el hijo derecho de cada nodo.

Despues de invertirlo, el recorrido `inOrden` deja de estar ordenado de menor a mayor porque el arbol queda como espejo del original.

Ejemplo de salida:

```text
===== Problema 5: invertir arbol =====
Antes de invertir:
          -> 80
     -> 70
          -> 60
-> 50
          -> 40
     -> 30
          -> 20
               -> 10
InOrden: 10 20 30 40 50 60 70 80
Despues de invertir:
               -> 10
          -> 20
     -> 30
          -> 40
-> 50
          -> 60
     -> 70
          -> 80
InOrden: 80 70 60 50 40 30 20 10
```

## Restricciones cumplidas

- No se usa `java.util.*`.
- No se usan librerias externas para la estructura del arbol.
- Los nuevos metodos estan en `ArbolBinarioBusqueda`.
- Cada metodo nuevo se demuestra desde `Principal`.
- El proyecto compila correctamente con `mvn compile`.

