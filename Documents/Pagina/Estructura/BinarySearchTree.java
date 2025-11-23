import java.util.Arrays;
import java.util.Comparator;

class BinarySearchTree<T extends Comparable<T>> {

    // Clase Interna para el Nodo
    private class Node {
        T key;
        Node left, right;

        public Node(T item) {
            key = item;
            left = right = null;
        }
    }

    private Node root;

    public BinarySearchTree() {
        root = null;
    }

    // =================================================================
    // 1. INSERCIÓN
    // =================================================================

    public void insert(T key) {
        root = insertRec(root, key);
    }

    private Node insertRec(Node root, T key) {
        // 1. Si el árbol está vacío, retorna un nuevo nodo.
        if (root == null) {
            root = new Node(key);
            return root;
        }

        // Compara el nuevo valor con el valor del nodo actual
        int comparison = key.compareTo(root.key);

        if (comparison < 0) {
            // El valor es menor, va a la izquierda
            root.left = insertRec(root.left, key);
        } else if (comparison > 0) {
            // El valor es mayor, va a la derecha
            root.right = insertRec(root.right, key);
        }
        // Si comparison == 0, la clave está repetida. La ignoramos.

        return root;
    }

    // =================================================================
    // 2. BÚSQUEDA (CON RECORRIDO)
    // =================================================================
    
//
  // [Image of Binary Search Tree Structure]
//
    
    public void search(T key) {
        System.out.print("Buscando clave " + key + ": ");
        // SOLUCIÓN: Usamos una cadena vacía ("") para iniciar el recorrido
        Node result = searchRec(root, key, ""); 
        
        if (result != null) {
            System.out.println("✅ ENCONTRADA.");
        } else {
            System.out.println("❌ NO ENCONTRADA.");
        }
    }

    private Node searchRec(Node root, T key, String path) {
        if (root == null) {
            // La ruta ya ha sido impresa antes de llegar al NULL
            return null;
        }
        
        System.out.print(root.key + (root.key.equals(key) ? "" : " -> "));
        
        int comparison = key.compareTo(root.key);

        if (comparison == 0) {
            return root; // Clave encontrada
        }

        if (comparison < 0) {
            // Ir a la izquierda
            return searchRec(root.left, key, path + root.key + " (I) -> ");
        } else {
            // Ir a la derecha
            return searchRec(root.right, key, path + root.key + " (D) -> ");
        }
    }

    // =================================================================
    // 3. ELIMINACIÓN
    // =================================================================

    public void delete(T key) {
        root = deleteRec(root, key);
        System.out.println("Clave " + key + " eliminada (o no encontrada).");
    }

    private Node deleteRec(Node root, T key) {
        if (root == null) {
            return root; // Clave no encontrada
        }

        int comparison = key.compareTo(root.key);

        if (comparison < 0) {
            // Clave está en el subárbol izquierdo
            root.left = deleteRec(root.left, key);
        } else if (comparison > 0) {
            // Clave está en el subárbol derecho
            root.right = deleteRec(root.right, key);
        } else {
            // Nodo encontrado, realizar la eliminación
            
            // Caso 1: 0 hijos o Caso 2: 1 hijo
            if (root.left == null) {
                return root.right;
            } else if (root.right == null) {
                return root.left;
            }

            // Caso 3: 2 hijos (reemplazar con el Sucesor Inorden)
            // Encontrar el menor de los valores en el subárbol derecho (Sucesor Inorden)
            root.key = minValue(root.right);

            // Eliminar el Sucesor Inorden de su posición original
            root.right = deleteRec(root.right, root.key);
        }
        return root;
    }

    // Método auxiliar para encontrar el valor mínimo (Sucesor Inorden)
    private T minValue(Node root) {
        T minv = root.key;
        while (root.left != null) {
            minv = root.left.key;
            root = root.left;
        }
        return minv;
    }

    // =================================================================
    // 4. REPRESENTACIÓN DEL ÁRBOL (Recorrido Inorden)
    // =================================================================

    public void inorder() {
        System.out.print("Recorrido Inorden (Ordenado): ");
        inorderRec(root);
        System.out.println();
    }

    private void inorderRec(Node root) {
        if (root != null) {
            inorderRec(root.left);
            System.out.print(root.key + " ");
            inorderRec(root.right);
        }
    }
}